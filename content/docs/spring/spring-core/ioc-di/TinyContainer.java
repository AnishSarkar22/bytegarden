// Inversion of control: a container creates and connects the objects, and main only asks for one
interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    EmailSender() {
        System.out.println("Container creates EmailSender");
    }

    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class OrderService {
    private final MessageSender sender;

    OrderService(MessageSender sender) {
        this.sender = sender;
        System.out.println("Container creates OrderService and gives it the sender");
    }

    void placeOrder(String item) {
        sender.send("Order placed for " + item);
    }
}

// A tiny hand-written version of what Spring's container does
class Container {
    private final MessageSender sender = new EmailSender();
    private final OrderService orderService = new OrderService(sender);

    OrderService getOrderService() {
        return orderService; // the same object every time
    }
}

public class TinyContainer {
    public static void main(String[] args) {
        Container container = new Container();
        // Container creates EmailSender
        // Container creates OrderService and gives it the sender

        OrderService service = container.getOrderService(); // no "new OrderService" here
        service.placeOrder("Book"); // Email: Order placed for Book

        System.out.println(service == container.getOrderService()); // true
    }
}
