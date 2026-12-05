// Making your own annotations, and reading them while the program runs (how JUnit-style tools work)
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class CustomAnnotation {
    public static void main(String[] args) throws Exception {
        // Read @Author from the class
        Author author = Report.class.getAnnotation(Author.class);
        System.out.println("Written by " + author.name() + ", version " + author.version());  // Written by Priya, version 2

        // A tiny "test runner": run only the methods marked @Check
        Method[] methods = Report.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));  // the order isn't guaranteed, so sort it
        Report report = new Report();
        for (Method m : methods) {
            Check check = m.getAnnotation(Check.class);
            if (check != null) {
                System.out.print(check.value() + ": ");
                m.invoke(report);
            }
        }
    }
}

// Kept until the program runs, and allowed only on classes
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Author {
    String name();
    int version() default 1;                     // optional: 1 if not given
}

// Kept until the program runs, and allowed only on methods
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Check {
    String value();                              // named "value", so @Check("...") is enough
}

@Author(name = "Priya", version = 2)
class Report {
    @Check("Title is set")
    void checkTitle() {
        System.out.println("OK");
    }

    @Check("Has pages")
    void checkPages() {
        System.out.println("OK");
    }

    void helper() {                              // no @Check: the runner skips it
        System.out.println("never printed");
    }
}
