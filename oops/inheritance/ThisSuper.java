package oops.inheritance;

class Rectangle {
    int length;
    int breadth;
    int x = 10;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
}

class Cuboid extends Rectangle {
    int height;
    int x = 20;

    Cuboid(int l, int b, int h) {
        super(l, b);
        this.height = h;
        // Verify constructor values
        System.out.println("Constructor values - Length: " + l + ", Breadth: " + b + ", Height: " + h);
    }

    void display() {
        System.out.println("Rectangle x: " + super.x);
        System.out.println("Cuboid x: " + x);
        System.out.println("Dimensions - Length: " + length + ", Breadth: " + breadth + ", Height: " + height);
    }
}

public class ThisSuper {
    public static void main(String[] args) {
        Cuboid c1 = new Cuboid(10, 5, 15);
        System.out.println("\nCuboid 1:-");
        c1.display();
        System.out.println("\n---\n");
        Cuboid c2 = new Cuboid(30, 10, 18);
        System.out.println("\nCuboid 2:-");
        c2.display();
    }
}