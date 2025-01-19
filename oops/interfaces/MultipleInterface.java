// multiple inheritance is not supported in Java, but it can be achieved by using interfaces

package oops.interfaces;

// First Interface
interface Printable {
    void print();
}

// Second Interface
interface Showable {
    void show();
}

// Class implementing both interfaces
class Document implements Printable, Showable {
    public void print() {
        System.out.println("Printing the document...");
    }

    public void show() {
        System.out.println("Showing the document...");
    }
}

// Main Class
public class MultipleInterface {
    public static void main(String[] args) {
        Document doc = new Document();
        doc.print();  // Output: Printing the document...
        doc.show();   // Output: Showing the document...
    }
}
