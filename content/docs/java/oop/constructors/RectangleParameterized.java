// Parameterized constructor: the same Rectangle, with its values given while creating it
class Rectangle {
    public double length;
    public double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;   // this.length is the field, length is the parameter
        this.breadth = breadth;
    }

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

public class RectangleParameterized {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10.5, 5.5); // created and set up in one line

        System.out.println("Area: " + r.area());              // Area: 57.75
        System.out.println("Perimeter: " + r.perimeter());    // Perimeter: 32.0
        System.out.println("Is it a square? " + r.isSquare()); // Is it a square? false
    }
}
