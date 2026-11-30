// Shows the ways an object stops being reachable and becomes eligible for garbage collection
class Box {
    String label;
    Box other;

    Box(String label) {
        this.label = label;
    }
}

public class Reachability {
    static Box saved; // a static field is a GC root

    public static void main(String[] args) {
        // 1. Setting the only reference to null
        Box a = new Box("A");
        a = null; // "A" is now unreachable -> eligible

        // 2. Reassigning the only reference
        Box b = new Box("B1");
        b = new Box("B2"); // "B1" is now unreachable -> eligible

        // 3. The method holding the only reference returns
        makeTemporary(); // "Temp" was only referenced from that method's frame

        // 4. A cycle with nothing outside pointing to it
        Box x = new Box("X");
        Box y = new Box("Y");
        x.other = y;
        y.other = x;
        x = null;
        y = null; // X and Y still point to each other, but nothing reachable points to them -> both eligible

        // 5. Still reachable: saved in a static field
        keepForever();
        System.out.println(saved.label); // Kept

        System.out.println(b.label); // B2
    }

    static void makeTemporary() {
        Box temp = new Box("Temp");
        System.out.println(temp.label); // Temp
    }

    static void keepForever() {
        Box kept = new Box("Kept");
        saved = kept; // escapes into a static field, so it outlives this method
    }
}
