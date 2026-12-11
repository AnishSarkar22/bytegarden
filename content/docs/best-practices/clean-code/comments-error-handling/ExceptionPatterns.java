// Shows three fixes: keep the cause, catch the narrow type, and put context in the message.
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Map;

public class ExceptionPatterns {
    static String loadConfig(String path) throws IOException {
        throw new IOException("disk read failed");
    }

    // 1. swallowed -> wrapped with cause
    static String swallowed(String path) {
        try {
            return loadConfig(path);
        } catch (IOException e) {
            return null; // the failure vanishes; a NullPointerException appears later, far away
        }
    }

    static String wrapped(String path) {
        try {
            return loadConfig(path);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot load config from [" + path + "]", e);
        }
    }

    // 2. broad catch -> narrow catch
    static int parseBroad(String text) {
        try {
            return Integer.parseInt(text);
        } catch (Exception e) {
            return -1; // also hides bugs that have nothing to do with parsing
        }
    }

    static int parseNarrow(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Quantity must be a whole number, received: [" + text + "]", e);
        }
    }

    // 3. no context -> context-rich message
    static void withdrawVague(Map<String, Double> balances, String account, double amount) {
        if (balances.get(account) < amount) throw new IllegalStateException("insufficient funds");
    }

    static void withdrawWithContext(Map<String, Double> balances, String account, double amount) {
        double balance = balances.get(account);
        if (balance < amount) {
            throw new IllegalStateException("Withdraw failed for account [" + account + "]: requested "
                    + amount + " but balance is " + balance);
        }
    }

    public static void main(String[] args) {
        System.out.println(swallowed("app.properties"));

        try {
            wrapped("app.properties");
        } catch (UncheckedIOException e) {
            System.out.println(e.getMessage() + " <- " + e.getCause());
        }

        System.out.println(parseBroad("12x"));
        try {
            parseNarrow("12x");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage() + " <- " + e.getCause().getClass().getSimpleName());
        }

        Map<String, Double> balances = Map.of("ACC-9", 40.0);
        try {
            withdrawVague(balances, "ACC-9", 100.0);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        try {
            withdrawWithContext(balances, "ACC-9", 100.0);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
