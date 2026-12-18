// A real Spring container wiring two beans that need each other through setters
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
class OrderService {
    private PaymentService paymentService;

    OrderService() {
        System.out.println("Order constructor");
    }

    @Autowired
    void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService gets PaymentService");
    }
}

@Component
class PaymentService {
    private OrderService orderService;

    PaymentService() {
        System.out.println("Payment constructor");
    }

    @Autowired
    void setOrderService(OrderService orderService) {
        this.orderService = orderService;
        System.out.println("PaymentService gets OrderService");
    }
}

public class SetterCycle {
    public static void main(String[] args) {
        new AnnotationConfigApplicationContext(OrderService.class, PaymentService.class);
        // Order constructor
        // Payment constructor
        // PaymentService gets OrderService
        // OrderService gets PaymentService
        System.out.println("Started"); // Started
    }
}
