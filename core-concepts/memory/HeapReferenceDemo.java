// Shows references on the stack pointing to objects on the heap, and that Java passes references by value
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

public class HeapReferenceDemo {
    public static void main(String[] args) {
        // Primitives: the value itself is copied
        int a = 5;
        int b = a;
        b = 7;
        System.out.println(a + " " + b); // 5 7

        // References: the reference is copied, both point to the same heap object
        Person p1 = new Person("Asha");
        Person p2 = p1;
        p2.name = "Ravi";
        System.out.println(p1.name);  // Ravi
        System.out.println(p1 == p2); // true (same object)

        // A method gets a copy of the reference: it can change the object...
        rename(p1);
        System.out.println(p1.name); // Meera

        // ...but reassigning its copy doesn't affect the caller's variable
        replace(p1);
        System.out.println(p1.name); // Meera

        // Two objects with the same content are still two different objects
        Person p3 = new Person("Meera");
        System.out.println(p1 == p3); // false

        // After this, the "Meera" object is still reachable through p1 and p2
        p2 = null;
        System.out.println(p1.name); // Meera
    }

    static void rename(Person p) {
        p.name = "Meera";
    }

    static void replace(Person p) {
        p = new Person("Kiran"); // only this method's copy now points to the new object
    }
}
