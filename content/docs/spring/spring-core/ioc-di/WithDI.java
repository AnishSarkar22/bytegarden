// Dependency injection: OrderService is given a sender, so any sender works
interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsSender implements MessageSender {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class OrderService {
    private final MessageSender sender;

    OrderService(MessageSender sender) { // the dependency comes in from outside
        this.sender = sender;
    }

    void placeOrder(String item) {
        sender.send("Order placed for " + item);
    }
}

public class WithDI {
    public static void main(String[] args) {
        OrderService byEmail = new OrderService(new EmailSender());
        byEmail.placeOrder("Book"); // Email: Order placed for Book

        OrderService bySms = new OrderService(new SmsSender()); // OrderService didn't change
        bySms.placeOrder("Pen"); // SMS: Order placed for Pen
    }
}
