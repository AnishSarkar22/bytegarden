// A singleton is shared, so per-user data in its field is shared too. A prototype is not shared
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
class SharedOrderService {
    private String customer; // per-user data in a singleton's field: every user shares it

    void start(String customer) {
        this.customer = customer;
    }

    String customer() {
        return customer;
    }
}

@Component
@Scope("prototype")
class CartSession {
    private String customer; // a prototype's field belongs to whoever asked for it

    void start(String customer) {
        this.customer = customer;
    }

    String customer() {
        return customer;
    }
}

public class SharedState {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SharedOrderService.class, CartSession.class);

        // Two users get "the" singleton. It is one object
        SharedOrderService forAsha = context.getBean(SharedOrderService.class);
        forAsha.start("Asha");
        SharedOrderService forBen = context.getBean(SharedOrderService.class);
        forBen.start("Ben");
        System.out.println(forAsha.customer()); // Ben (Asha's data was overwritten)

        // Two users get their own prototype
        CartSession cartForAsha = context.getBean(CartSession.class);
        cartForAsha.start("Asha");
        CartSession cartForBen = context.getBean(CartSession.class);
        cartForBen.start("Ben");
        System.out.println(cartForAsha.customer()); // Asha (not touched by Ben)
    }
}
