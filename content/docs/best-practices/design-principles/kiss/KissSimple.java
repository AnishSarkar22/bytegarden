// KISS: the same report as one clear method, plus Optional to keep "may be absent" visible.
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class KissSimple {
    public static void main(String[] args) {
        System.out.println(dailyReport(List.of(10, 20, 30)));

        Map<Integer, String> emails = Map.of(1, "ann@corp.com");
        System.out.println(findEmail(emails, 1).map(String::toUpperCase).orElse("unknown")); // ANN@CORP.COM
        System.out.println(findEmail(emails, 2).map(String::toUpperCase).orElse("unknown")); // unknown
    }

    static String dailyReport(List<Integer> values) {
        int total = values.stream().mapToInt(Integer::intValue).sum();
        return "Daily report\nTotal: " + total;
    }

    static Optional<String> findEmail(Map<Integer, String> emails, int id) {
        return Optional.ofNullable(emails.get(id));
    }
}
