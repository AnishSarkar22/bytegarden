// program to demonstrate overriding within inheritance in Java
package methods;

class Super {
    void display() {
        System.out.println("Hello");
    }
}

class Sub extends Super {
    void display() {                  // Overriding the display method
        System.out.println("Hello Welcome");
    }
    void function1() {                  // Overriding the display method
        System.out.println("Hello asd");
    }
}

public class OverridingInherit {
    public static void main(String[] args) {
        Super su = new Super();       // Superclass object
        su.display();                 // Prints "Hello"

        System.out.println("----------");

        Sub sb = new Sub();           // Subclass object
        sb.display();                 // Prints "Hello Welcome"
        sb.function1();
        System.out.println("----------");

        Super s = new Sub();          // Superclass reference to subclass object
        s.display();                  // Prints "Hello Welcome"
        // The display() method from Sub class is called due to method overriding - this
        // demonstrates runtime polymorphism where the JVM determines which method to
        // execute based on the actual object type, not the reference type
    }
}