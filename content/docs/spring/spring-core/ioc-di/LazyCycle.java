// A constructor cycle that starts, because one constructor parameter is @Lazy
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
class OrderService {
    OrderService(@Lazy PaymentService paymentService) {
        System.out.println("OrderService created with a stand-in for PaymentService");
    }
}

@Component
class PaymentService {
    PaymentService(OrderService orderService) {
        System.out.println("PaymentService created with the real OrderService");
    }
}

public class LazyCycle {
    public static void main(String[] args) {
        new AnnotationConfigApplicationContext(OrderService.class, PaymentService.class);
        // OrderService created with a stand-in for PaymentService
        // PaymentService created with the real OrderService
        System.out.println("Started"); // Started
    }
}
