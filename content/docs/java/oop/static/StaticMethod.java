// A static method is called on the class, and can use instance data only through an object

class Calculator {
    static int add(int a, int b) {
        return a + b;
    }
}

class Player {
    String name;

    Player(String name) {
        this.name = name;
    }

    // static void show() { System.out.println(name); } // error: non-static variable name cannot be referenced from a static context

    static void show(Player s) {
        System.out.println("Player: " + s.name);  // OK: uses a specific object's name
    }
}

public class StaticMethod {
    public static void main(String[] args) {
        System.out.println(Calculator.add(5, 3)); // 8 (no object needed)
        System.out.println(Math.sqrt(16));        // 4.0 (a static method from Java's library)

        Player s = new Player("Anish");
        Player.show(s);                           // Player: Anish
    }
}
