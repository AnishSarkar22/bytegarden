// Simple Factory: callers ask for a notification by name, and one method decides which class to create.
public class SimpleFactoryDemo {
    public static void main(String[] args) {
        Notification email = NotificationFactory.create("email");
        email.send("Leave approved");

        NotificationFactory.create("sms").send("Leave approved");

        try {
            NotificationFactory.create("fax");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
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

class NotificationFactory {
    static Notification create(String type) {
        switch (type) {
            case "email": return new EmailNotification();
            case "sms":   return new SmsNotification();
            // case "push": return new PushNotification(); <- adding Push means editing this method
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}
