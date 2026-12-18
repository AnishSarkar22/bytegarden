// A lazy singleton is created on first use, and it is still only one object
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
class ReportGenerator {
    ReportGenerator() {
        System.out.println("ReportGenerator created");
    }
}

public class LazySingleton {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ReportGenerator.class);
        System.out.println("Container started"); // Container started (nothing created yet)

        ReportGenerator first = context.getBean(ReportGenerator.class);  // ReportGenerator created
        ReportGenerator second = context.getBean(ReportGenerator.class); // nothing printed: same object
        System.out.println(first == second); // true
    }
}
