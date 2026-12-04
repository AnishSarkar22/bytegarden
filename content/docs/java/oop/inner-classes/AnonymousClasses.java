// Anonymous inner classes: implementing an interface, extending an abstract class, extending a normal class
public class AnonymousClasses {
    public static void main(String[] args) {
        // 1. Implementing an interface
        Greeter polite = new Greeter() {
            public void greet(String name) {
                System.out.println("Good morning, " + name);
            }
        };
        polite.greet("Priya");                   // Good morning, Priya

        // 2. Extending an abstract class: the arguments go to Shape's constructor
        Shape square = new Shape("Square") {
            double area() {
                return 5 * 5;
            }
        };
        square.describe();                       // Square area: 25.0

        // 3. Extending a normal class: changes one method, for this object only
        Counter normal = new Counter();
        Counter byTwo = new Counter() {
            @Override
            int next(int n) {
                return n + 2;
            }
        };
        System.out.println(normal.next(1) + " " + byTwo.next(1)); // 2 3

        // 4. Using a local variable: it must never change after being set
        String mark = "!";
        Greeter loud = new Greeter() {
            public void greet(String name) {
                System.out.println(name.toUpperCase() + mark);
            }
        };
        loud.greet("rahul");                     // RAHUL!

        // Each anonymous class still gets a name from the compiler
        System.out.println(polite.getClass().getName()); // AnonymousClasses$1
        System.out.println(square.getClass().getName()); // AnonymousClasses$2
    }
}

interface Greeter {
    void greet(String name);
}

abstract class Shape {
    private String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    void describe() {
        System.out.println(name + " area: " + area());
    }
}

class Counter {
    int next(int n) {
        return n + 1;
    }
}
