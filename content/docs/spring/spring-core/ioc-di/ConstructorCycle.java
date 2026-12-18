// A real Spring container failing to wire two beans that need each other through constructors
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
class OrderService {
    OrderService(PaymentService paymentService) {
    }
}

@Component
class PaymentService {
    PaymentService(OrderService orderService) {
    }
}

public class ConstructorCycle {
    public static void main(String[] args) {
        try {
            new AnnotationConfigApplicationContext(OrderService.class, PaymentService.class);
            System.out.println("Started");
        } catch (Exception e) {
            // the exception is wrapped once for each bean Spring was building: follow the causes down
            for (Throwable t = e; t != null; t = t.getCause()) {
                System.out.println(t.getClass().getSimpleName());
            }
            // UnsatisfiedDependencyException
            // UnsatisfiedDependencyException
            // BeanCurrentlyInCreationException
        }
    }
}
