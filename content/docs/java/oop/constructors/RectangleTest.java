// Default constructor: Rectangle has no constructor of its own, so the fields are set one by one
class Rectangle {
    public double length;  // default value: 0.0
    public double breadth; // default value: 0.0

    public double area() {
        return length * breadth;
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }

    public boolean isSquare() {
        return length == breadth;
    }
}

public class RectangleTest {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(); // the compiler's default constructor
        r.length = 10.5;
        r.breadth = 5.5;

        System.out.println("Area: " + r.area());              // Area: 57.75
        System.out.println("Perimeter: " + r.perimeter());    // Perimeter: 32.0
        System.out.println("Is it a square? " + r.isSquare()); // Is it a square? false
    }
}
