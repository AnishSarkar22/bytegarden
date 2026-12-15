// OCP with Strategy: crypto is a new class, the processor is not touched.
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OcpStrategy {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(100, new CreditCardStrategy()); // Card payment: 100.0
        processor.process(50, new PayPalStrategy());      // PayPal payment: 50.0
        processor.process(75, new CryptoStrategy());      // Crypto payment: 75.0 (added later)
        processor.process(10, amount -> System.out.println("Voucher payment: " + amount)); // a lambda is a strategy too

        // The JDK does the same: the sort is fixed, the order is the injected strategy
        List<String> names = new ArrayList<>(List.of("Cara", "Ann", "Bob"));
        names.sort(Comparator.naturalOrder());
        System.out.println(names); // [Ann, Bob, Cara]
        names.sort(Comparator.reverseOrder());
        System.out.println(names); // [Cara, Bob, Ann]
    }
}

interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Card payment: " + amount);
    }
}

class PayPalStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("PayPal payment: " + amount);
    }
}

class CryptoStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Crypto payment: " + amount);
    }
}

class PaymentProcessor {
    void process(double amount, PaymentStrategy strategy) {
        strategy.pay(amount);
    }
}
