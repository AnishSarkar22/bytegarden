// program to calculate the area and perimeter of a rectangle and also to check if it is a square or not
package oops.constructors;

class Rectangle {
    public double length;
    public double breadth;

    public double area() {
        return length * breadth;
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }

    public boolean isSquare() {
        if (length == breadth)
            return true;
        else
            return false;
    }

}

public class RectangleTest {

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.length = 10.5;
        r.breadth = 5.5;

        System.out.println("Area" + r.area());
        System.out.println("Perimeter" + r.perimeter());

        System.out.println("Is it a Square" + r.isSquare());
    }

}



// The below is the code for the same program using parameterized constructor


// class Rectangle {
//     public double length;
//     public double breadth;

//     // Parameterized constructor
//     public Rectangle(double length, double breadth) {
//         this.length = length;
//         this.breadth = breadth;
//     }

//     public double area() {
//         return length * breadth;
//     }

//     public double perimeter() {
//         return 2 * (length + breadth);
//     }

//     public boolean isSquare() {
//         return length == breadth;
//     }
// }

// public class P1 {
//     public static void main(String[] args) {
//         // Using the parameterized constructor
//         Rectangle r = new Rectangle(10.5, 5.5);

//         System.out.println("Area: " + r.area());
//         System.out.println("Perimeter: " + r.perimeter());
//         System.out.println("Is it a Square? " + r.isSquare());
//     }
// }