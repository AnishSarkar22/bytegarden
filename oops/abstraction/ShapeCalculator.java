package oops.abstraction;

abstract class Shape {
    abstract public double perimeter();

    abstract public double area();
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double perimeter() {
        return 2 * (length + breadth);
    }

    @Override
    public double area() {
        return length * breadth;
    }
}

public class ShapeCalculator {
    public static void main(String[] args) {
        // Create a Rectangle
        Rectangle rectangle = new Rectangle(10, 5);

        // Polymorphism: Shape reference pointing to a Rectangle object
        Shape shape = rectangle;

        System.out.println("Rectangle Area: " + shape.area());
        System.out.println("Rectangle Perimeter: " + shape.perimeter());

        // Create a Circle
        Circle circle = new Circle(7);
        shape = circle; // Polymorphism: Shape reference pointing to a Circle object

        System.out.println("Circle Area: " + shape.area());
        System.out.println("Circle Perimeter: " + shape.perimeter());
    }
}