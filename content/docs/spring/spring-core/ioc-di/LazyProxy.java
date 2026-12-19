// What @Lazy on a constructor parameter really injects: a stand-in, not the real bean
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
class OrderService {
    private final PaymentService paymentService;

    OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService created");
    }

    PaymentService paymentService() {
        return paymentService;
    }

    void placeOrder() {
        System.out.println("placeOrder called");
        paymentService.pay(); // goes through the stand-in to the real PaymentService
    }
}

@Component
class PaymentService {
    PaymentService(OrderService orderService) {
        System.out.println("PaymentService created");
    }

    void pay() {
        System.out.println("Payment done");
    }
}

public class LazyProxy {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(OrderService.class, PaymentService.class);
        // OrderService created
        // PaymentService created    (the real one is still built at startup, just after OrderService)
        System.out.println("Container started"); // Container started

        OrderService order = context.getBean(OrderService.class);
        PaymentService real = context.getBean(PaymentService.class);

        System.out.println(order.paymentService() == real); // false (the field holds a stand-in)
        System.out.println(order.paymentService().getClass() == PaymentService.class); // false (a generated subclass)
        System.out.println(real.getClass() == PaymentService.class); // true

        order.placeOrder();
        // placeOrder called
        // Payment done           (the stand-in passed the call on to the real PaymentService)
    }
}
