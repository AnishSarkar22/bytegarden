// Simple Factory (static switch) next to Factory Method (override): what changes when Push is added.
public class FactoryMethodDemo {
    public static void main(String[] args) {
        // Simple Factory: the caller picks by string, the factory has a switch
        SimpleFactory.create("email").send("Leave approved");
        SimpleFactory.create("sms").send("Leave approved");

        // Factory Method: the subclass IS the choice
        new EmailNotificationService().notifyUser("Payroll processed");
        new SmsNotificationService().notifyUser("Payroll processed");
        new PushNotificationService().notifyUser("Payroll processed"); // new: 2 new classes, 0 edits
    }
}

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) { System.out.println("Email: " + message); }
}

class SmsNotification implements Notification {
    public void send(String message) { System.out.println("SMS: " + message); }
}

class PushNotification implements Notification {
    public void send(String message) { System.out.println("Push: " + message); }
}

// ---- Simple Factory: adding Push means EDITING this method ----
class SimpleFactory {
    static Notification create(String type) {
        switch (type) {
            case "email": return new EmailNotification();
            case "sms":   return new SmsNotification();
            // case "push": return new PushNotification();   <- the edit
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}

// ---- Factory Method: Creator with a template method and a hook ----
abstract class NotificationService {
    // template method: the business logic, never edited to add a channel
    void notifyUser(String message) {
        Notification notification = createNotification(); // calls the factory method
        notification.send(message);
    }

    // factory method (the hook): subclasses decide the concrete product
    protected abstract Notification createNotification();
}

class EmailNotificationService extends NotificationService {
    @Override
    protected Notification createNotification() { return new EmailNotification(); }
}

class SmsNotificationService extends NotificationService {
    @Override
    protected Notification createNotification() { return new SmsNotification(); }
}

class PushNotificationService extends NotificationService {
    @Override
    protected Notification createNotification() { return new PushNotification(); }
}
