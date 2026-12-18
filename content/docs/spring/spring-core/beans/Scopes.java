// Singleton vs prototype: when the objects are created, and how many there are
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
class ReportConfig {
    ReportConfig() {
        System.out.println("ReportConfig created");
    }
}

@Component
@Scope("prototype")
class ShoppingCart {
    ShoppingCart() {
        System.out.println("ShoppingCart created");
    }
}

public class Scopes {
    public static void main(String[] args) {
        System.out.println("Starting the container");
        ApplicationContext context = new AnnotationConfigApplicationContext(ReportConfig.class, ShoppingCart.class);
        // Starting the container
        // ReportConfig created      (the singleton is created at startup)
        System.out.println("Container started"); // Container started

        ReportConfig config1 = context.getBean(ReportConfig.class);
        ReportConfig config2 = context.getBean(ReportConfig.class);
        System.out.println(config1 == config2); // true (the same object, nothing new created)

        ShoppingCart cart1 = context.getBean(ShoppingCart.class); // ShoppingCart created
        ShoppingCart cart2 = context.getBean(ShoppingCart.class); // ShoppingCart created
        System.out.println(cart1 == cart2); // false (a new object each time it is asked for)
    }
}
