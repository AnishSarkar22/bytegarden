// OCP violation: every new payment type means editing the processor's if/else chain.
public class OcpIfElse {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process("card", 100); // Card payment: 100.0
        processor.process("paypal", 50); // PayPal payment: 50.0
    }
}

class PaymentProcessor {
    void process(String type, double amount) {
        if (type.equals("card")) {
            System.out.println("Card payment: " + amount);
        } else if (type.equals("paypal")) {
            System.out.println("PayPal payment: " + amount);
        } else {
            throw new IllegalArgumentException("Unknown payment type: " + type);
        }
        // adding "crypto" means editing this method, and risking the branches above
    }
}
