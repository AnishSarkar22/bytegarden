// An anonymous object is created and used on one line, without being stored in a variable

class Calculator {
    int add(int a, int b) {
        return a + b;
    }
}

class Counter {
    int count = 0;

    int increment() {
        count++;
        return count;
    }
}

class Printer {
    void print(Counter c) {
        System.out.println("Printer got a counter at " + c.count);
    }
}

public class AnonymousObject {
    public static void main(String[] args) {
        // 1. Needed only once: no variable
        System.out.println(new Calculator().add(5, 3)); // 8

        // 2. Each new creates a separate object, so the count starts again
        System.out.println(new Counter().increment()); // 1
        System.out.println(new Counter().increment()); // 1 (a different counter)

        // To keep using the same object, give it a name
        Counter c = new Counter();
        c.increment();
        System.out.println(c.increment()); // 2 (same counter both times)

        // 3. Passed straight into a method
        new Printer().print(new Counter()); // Printer got a counter at 0
    }
}
