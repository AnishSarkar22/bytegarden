// Singleton means one object per bean definition: two @Bean methods give two objects of one class
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class OrderService {
    OrderService() {
        System.out.println("OrderService created");
    }
}

@Configuration
class AppConfig {
    @Bean
    OrderService getOrder() {
        return new OrderService();
    }

    @Bean
    OrderService getOrder2() {
        return new OrderService();
    }
}

public class TwoDefinitions {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        // OrderService created
        // OrderService created      (two definitions, so two objects, both made at startup)
        System.out.println("Container started"); // Container started

        OrderService a1 = (OrderService) context.getBean("getOrder");
        OrderService a2 = (OrderService) context.getBean("getOrder");
        OrderService b = (OrderService) context.getBean("getOrder2");
        System.out.println(a1 == a2); // true (same name, same object: nothing new created)
        System.out.println(a1 == b);  // false (different name, a different object)

        try {
            context.getBean(OrderService.class);
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName()); // NoUniqueBeanDefinitionException (two beans of this type)
        }
    }
}
