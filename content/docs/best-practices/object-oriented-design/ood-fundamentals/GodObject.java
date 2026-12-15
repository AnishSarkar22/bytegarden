// Anti-pattern: a God Object takes every responsibility; the fix is one class per reason to change.
public class GodObject {
    public static void main(String[] args) {
        new ShopManager().checkout("Ann", 100);

        PriceCalculator calculator = new PriceCalculator();
        Mailer mailer = new Mailer();
        double total = calculator.withTax(100);
        mailer.send("Ann", "Total: " + total);
    }
}

// Pricing, e-mail and storage all change for different reasons, yet live in one class
class ShopManager {
    void checkout(String customer, double price) {
        double total = price * 1.2;                                  // pricing
        System.out.println("Mail to " + customer + ": " + total);    // notification
        System.out.println("Saved order for " + customer);           // persistence
    }
}

class PriceCalculator {
    double withTax(double price) {
        return price * 1.2;
    }
}

class Mailer {
    void send(String customer, String text) {
        System.out.println("Mail to " + customer + ": " + text);
    }
}
