// The three kinds of interface: normal (several methods), functional (one method) and marker (no methods)
import java.io.Serializable;
import java.util.function.Predicate;

public class InterfaceTypes {
    public static void main(String[] args) {
        // 1. Normal interface: the class writes every method
        Payment upi = new Upi();
        upi.pay(500);                            // Paid 500 by UPI
        upi.refund(100);                         // Refunded 100 to UPI

        // 2. Functional interface: one method, so a lambda can replace a whole class
        Greeter formal = new FormalGreeter();
        Greeter casual = name -> System.out.println("Hi " + name);
        formal.greet("Priya");                   // Good morning, Priya
        casual.greet("Rahul");                   // Hi Rahul

        // Java's own functional interfaces work the same way
        Runnable task = () -> System.out.println("Task running");
        task.run();                              // Task running
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(4));      // true

        // 3. Marker interface: no methods, the code checks the tag with instanceof
        Item[] cart = { new Book(500), new Laptop(50000) };
        for (Item item : cart) {
            System.out.println(item.name() + ": " + finalPrice(item)); // Book: 450, then Laptop: 50000
        }

        // Serializable is Java's own marker: "objects of this class may be saved"
        System.out.println(new Book(500) instanceof Serializable);     // true
        System.out.println(new Laptop(50000) instanceof Serializable); // false
    }

    static int finalPrice(Item item) {
        if (item instanceof Discountable) {      // only tagged items get 10% off
            return item.price() * 90 / 100;
        }
        return item.price();
    }
}

// Normal interface
interface Payment {
    void pay(int amount);
    void refund(int amount);
}

class Upi implements Payment {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " by UPI");
    }

    public void refund(int amount) {
        System.out.println("Refunded " + amount + " to UPI");
    }
}

// Functional interface: exactly one abstract method
@FunctionalInterface
interface Greeter {
    void greet(String name);
}

class FormalGreeter implements Greeter {
    public void greet(String name) {
        System.out.println("Good morning, " + name);
    }
}

// Marker interface: empty, used only as a tag
interface Discountable { }

interface Item {
    String name();
    int price();
}

class Book implements Item, Discountable, Serializable {
    private int price;

    Book(int price) {
        this.price = price;
    }

    public String name() { return "Book"; }
    public int price() { return price; }
}

class Laptop implements Item {
    private int price;

    Laptop(int price) {
        this.price = price;
    }

    public String name() { return "Laptop"; }
    public int price() { return price; }
}
