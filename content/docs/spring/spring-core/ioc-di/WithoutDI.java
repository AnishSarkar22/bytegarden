// The problem: OrderService creates its own EmailSender, so it's stuck with email
class EmailSender {
    void send(String message) {
        System.out.println("Email: " + message);
    }
}

class OrderService {
    private final EmailSender sender = new EmailSender(); // creates what it needs, by itself

    void placeOrder(String item) {
        sender.send("Order placed for " + item);
    }
}

public class WithoutDI {
    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.placeOrder("Book"); // Email: Order placed for Book
        // To send an SMS instead, you have to change the OrderService class
    }
}
