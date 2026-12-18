// How a container can find classes, read their constructors and create them in dependency order, using reflection
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Retention(RetentionPolicy.RUNTIME) // keep the annotation, so it can be read while the program runs
@interface Component {
}

interface MessageSender {
    void send(String message);
}

@Component
class EmailSender implements MessageSender {
    EmailSender() {
        System.out.println("  creating EmailSender");
    }

    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

@Component
class OrderService {
    private final MessageSender sender;

    OrderService(MessageSender sender) {
        this.sender = sender;
        System.out.println("  creating OrderService");
    }

    void placeOrder(String item) {
        sender.send("Order placed for " + item);
    }
}

// Not a component: the container ignores it
class Order {
}

// A blueprint: which class, and which constructor to call
record BeanDefinition(Class<?> type, Constructor<?> constructor) {
}

class MiniContainer {
    private final Map<Class<?>, BeanDefinition> definitions = new LinkedHashMap<>();
    private final Map<Class<?>, Object> beans = new HashMap<>();

    MiniContainer(Class<?>... candidates) throws Exception {
        // Steps 1 and 2: find the @Component classes and create a definition for each
        System.out.println("Creating definitions:");
        for (Class<?> candidate : candidates) {
            if (!candidate.isAnnotationPresent(Component.class)) {
                System.out.println("  skipping " + candidate.getSimpleName());
                continue;
            }
            Constructor<?> constructor = candidate.getDeclaredConstructors()[0];
            definitions.put(candidate, new BeanDefinition(candidate, constructor));
            System.out.println("  " + candidate.getSimpleName() + " needs "
                    + Arrays.toString(constructor.getParameterTypes()));
        }

        // Step 3: only now create the objects
        System.out.println("Creating beans:");
        for (Class<?> type : definitions.keySet()) {
            getBean(type);
        }
    }

    Object getBean(Class<?> type) throws Exception {
        for (BeanDefinition definition : definitions.values()) {
            if (!type.isAssignableFrom(definition.type())) {
                continue; // not this one
            }
            Object existing = beans.get(definition.type());
            if (existing != null) {
                return existing; // one object per bean
            }
            Constructor<?> constructor = definition.constructor();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Object[] arguments = new Object[parameterTypes.length];
            for (int i = 0; i < parameterTypes.length; i++) {
                arguments[i] = getBean(parameterTypes[i]); // creates the dependency first
            }
            Object bean = constructor.newInstance(arguments); // no "new OrderService" in this code
            beans.put(definition.type(), bean);
            return bean;
        }
        throw new IllegalStateException("No bean of type " + type.getSimpleName());
    }
}

public class ReflectionWiring {
    public static void main(String[] args) throws Exception {
        // OrderService is listed first, but it needs the sender, so the sender is created first
        MiniContainer container = new MiniContainer(OrderService.class, Order.class, EmailSender.class);
        // Creating definitions:
        //   OrderService needs [interface MessageSender]
        //   skipping Order
        //   EmailSender needs []
        // Creating beans:
        //   creating EmailSender
        //   creating OrderService

        OrderService service = (OrderService) container.getBean(OrderService.class);
        service.placeOrder("Book"); // Email: Order placed for Book
    }
}
