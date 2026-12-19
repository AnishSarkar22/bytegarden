// BeanFactory and ApplicationContext are interfaces: a plain factory is lazy and skips @Autowired, a context is eager and handles it
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class MessageSender {
}

class OrderService {
    @Autowired
    MessageSender sender;

    OrderService() {
        System.out.println("OrderService created");
    }
}

public class FactoryVsContext {
    public static void main(String[] args) {
        // A plain BeanFactory: DefaultListableBeanFactory is the class behind the interface
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        factory.registerBeanDefinition("orderService", new RootBeanDefinition(OrderService.class));
        factory.registerBeanDefinition("messageSender", new RootBeanDefinition(MessageSender.class));
        System.out.println("Factory ready"); // nothing was created yet (lazy)
        OrderService fromFactory = factory.getBean(OrderService.class); // OrderService created
        System.out.println("Factory sender: " + fromFactory.sender); // Factory sender: null (@Autowired ignored)

        // An ApplicationContext: the constructor creates the singletons and processes @Autowired
        var context = new AnnotationConfigApplicationContext(OrderService.class, MessageSender.class);
        System.out.println("Context ready"); // OrderService was already created (eager)
        OrderService fromContext = context.getBean(OrderService.class);
        System.out.println("Context sender is set: " + (fromContext.sender != null)); // true

        // The context does not create beans itself: it holds a factory and delegates to it
        System.out.println(context.getBeanFactory().getClass().getSimpleName()); // DefaultListableBeanFactory
    }
}
