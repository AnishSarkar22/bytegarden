// The three ways to inject, and what each one sees while the object is being built
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
class EmailSender {
}

@Component
class ByConstructor {
    private final EmailSender sender;

    ByConstructor(EmailSender sender) {
        this.sender = sender;
        System.out.println("Constructor: in the constructor, sender is null? " + (this.sender == null));
    }
}

@Component
class BySetter {
    private EmailSender sender;

    BySetter() {
        System.out.println("Setter: in the constructor, sender is null? " + (sender == null));
    }

    @Autowired
    void setSender(EmailSender sender) {
        this.sender = sender;
        System.out.println("Setter: setter called, sender is null? " + (this.sender == null));
    }
}

@Component
class ByField {
    @Autowired
    private EmailSender sender;

    ByField() {
        System.out.println("Field: in the constructor, sender is null? " + (sender == null));
    }

    void check() {
        System.out.println("Field: after startup, sender is null? " + (sender == null));
    }
}

public class InjectionTypes {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(
                EmailSender.class, ByConstructor.class, BySetter.class, ByField.class);
        // Constructor: in the constructor, sender is null? false
        // Setter: in the constructor, sender is null? true
        // Setter: setter called, sender is null? false
        // Field: in the constructor, sender is null? true
        context.getBean(ByField.class).check(); // Field: after startup, sender is null? false
    }
}
