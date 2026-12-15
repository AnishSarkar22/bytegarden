// OCP with Strategy: crypto is a new class, and PaymentProcessor is not touched.
public class OcpStrategy {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(100, new CreditCardStrategy()); // Card payment: 100.0
        processor.process(50, new PayPalStrategy());      // PayPal payment: 50.0
        processor.process(75, new CryptoStrategy());      // Crypto payment: 75.0 (added later)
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
