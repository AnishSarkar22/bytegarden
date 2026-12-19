// An ApplicationContext is a BeanFactory: ask it for a bean instead of calling new
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
class EmailService {
}

public class BeanFactoryDemo {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(EmailService.class);

        BeanFactory factory = context; // an ApplicationContext is a BeanFactory
        System.out.println(factory instanceof BeanFactory); // true

        EmailService first = factory.getBean(EmailService.class);
        EmailService second = factory.getBean(EmailService.class);
        System.out.println(first == second); // true (singleton: the same object every time)
    }
}
