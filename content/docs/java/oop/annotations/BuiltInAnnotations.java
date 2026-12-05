// Java's built-in annotations: @Override, @FunctionalInterface, @Deprecated and @SuppressWarnings
import java.util.ArrayList;
import java.util.List;

public class BuiltInAnnotations {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();                               // Woof

        Calculator add = (x, y) -> x + y;
        System.out.println(add.apply(2, 3));     // 5

        Printer p = new Printer();
        p.printOld("report");                    // [old] report
        p.print("report");                       // report

        System.out.println(Lists.names());       // [Priya, Rahul]
    }
}

class Animal {
    void sound() {
        System.out.println("...");
    }
}

class Dog extends Animal {
    @Override                                    // the compiler checks that this really overrides
    void sound() {
        System.out.println("Woof");
    }
}

@FunctionalInterface                             // the compiler checks there is exactly one abstract method
interface Calculator {
    int apply(int x, int y);
}

class Printer {
    /** @deprecated use {@link #print(String)} instead */
    @Deprecated(since = "2.0")                   // code in other classes that calls it gets a warning
    void printOld(String text) {
        System.out.println("[old] " + text);
    }

    void print(String text) {
        System.out.println(text);
    }
}

class Lists {
    @SuppressWarnings("unchecked")               // "I know this cast is unchecked, don't warn me"
    static List<String> names() {
        Object raw = new ArrayList<>(List.of("Priya", "Rahul"));
        return (List<String>) raw;
    }
}
