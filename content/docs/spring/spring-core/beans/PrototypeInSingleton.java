// A prototype injected into a singleton is injected once, so the singleton keeps the same one
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
class ShoppingCart {
    ShoppingCart() {
        System.out.println("ShoppingCart created");
    }
}

@Component
class CheckoutService {
    private final ShoppingCart injectedCart;
    private final ObjectProvider<ShoppingCart> cartProvider;

    CheckoutService(ShoppingCart cart, ObjectProvider<ShoppingCart> cartProvider) {
        this.injectedCart = cart;
        this.cartProvider = cartProvider;
    }

    ShoppingCart injectedCart() {
        return injectedCart;
    }

    ShoppingCart newCart() {
        return cartProvider.getObject(); // asks the container for a fresh one
    }
}

public class PrototypeInSingleton {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ShoppingCart.class, CheckoutService.class);
        // ShoppingCart created      (once, while CheckoutService is built)

        CheckoutService service = context.getBean(CheckoutService.class);
        System.out.println(service.injectedCart() == service.injectedCart()); // true (stuck with one cart)

        ShoppingCart cart1 = service.newCart(); // ShoppingCart created
        ShoppingCart cart2 = service.newCart(); // ShoppingCart created
        System.out.println(cart1 == cart2); // false (a fresh cart each time)
    }
}
