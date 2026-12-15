// LSP fix: a narrower contract (area) that both shapes can honour, and Flyable only for birds that fly.
import java.util.List;

public class LspShapes {
    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Rect(5, 4), new Sq(5));
        for (Shape shape : shapes) {
            System.out.println(shape + " area: " + shape.area());
        }

        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();
        System.out.println(sparrow.name() + ": " + sparrow.fly()); // Sparrow: flaps
        System.out.println(penguin.name() + " cannot fly: it is not Flyable");
    }
}

interface Shape {
    int area();
}

record Rect(int width, int height) implements Shape {
    public int area() {
        return width * height;
    }
}

record Sq(int side) implements Shape {
    public int area() {
        return side * side;
    }
}

interface Bird {
    String name();
}

interface Flyable {
    String fly();
}

class Sparrow implements Bird, Flyable {
    public String name() {
        return "Sparrow";
    }

    public String fly() {
        return "flaps";
    }
}

class Penguin implements Bird { // no fly() to break
    public String name() {
        return "Penguin";
    }
}
