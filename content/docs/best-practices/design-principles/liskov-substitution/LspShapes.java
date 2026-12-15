// LSP fix: both shapes promise only area(), and only birds that can fly implement Flyable.
public class LspShapes {
    public static void main(String[] args) {
        Shape[] shapes = { new Rect(5, 4), new Sq(5) };
        for (Shape shape : shapes) {
            System.out.println("area: " + shape.area());
        }

        Flyable sparrow = new Sparrow();
        System.out.println(sparrow.fly()); // flaps
        // Flyable penguin = new Penguin(); // does not compile: a Penguin is not Flyable
    }
}

interface Shape {
    int area();
}

class Rect implements Shape {
    private final int width;
    private final int height;

    Rect(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int area() { return width * height; }
}

class Sq implements Shape {
    private final int side;

    Sq(int side) { this.side = side; }

    public int area() { return side * side; }
}

interface Flyable {
    String fly();
}

class Sparrow implements Flyable {
    public String fly() { return "flaps"; }
}

class Penguin { // no fly() to break
}
