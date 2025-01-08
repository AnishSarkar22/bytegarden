package introduction;

class Example {
    // Static variable (shared across all instances)
    static int staticCounter = 0;

    // Static initialization block
    static {
        System.out.println("Static block executed when class is loaded");
    }

    // Final variable (constant, cannot be changed)
    final int finalId;

    // Static final variable (constant shared by all instances)
    static final String COMPANY_NAME = "Tech Corp";

    Example(int id) {
        this.finalId = id;
        staticCounter++;
    }

    static void displayStaticInfo() {
        System.out.println("Company: " + COMPANY_NAME);
        System.out.println("Total objects created: " + staticCounter);
    }

    final void displayFinalInfo() {
        System.out.println("Object ID: " + finalId);
        // finalId = 200; // Would cause error - final variables can't be modified
    }
}

final class FinalClass {
    void showMessage() {
        System.out.println("This is a final class");
    }
}

// This would cause error:
// class ChildClass extends FinalClass {} // Can't inherit from final class

public class StaticFinal {
    public static void main(String[] args) {
        // Static members can be accessed without instance
        System.out.println("Initial count: " + Example.staticCounter);

        Example obj1 = new Example(101);
        Example obj2 = new Example(102);

        // Static method called on class
        Example.displayStaticInfo();

        // Final methods called on instances
        obj1.displayFinalInfo();
        obj2.displayFinalInfo();

        // Demonstrate static variable sharing
        System.out.println("Both objects share counter: " + Example.staticCounter); // Shows 2

        FinalClass finalObj = new FinalClass();
        finalObj.showMessage();
    }
}