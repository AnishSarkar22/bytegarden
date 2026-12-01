// Downcasting: a parent reference back to a child type (explicit, checked at runtime)
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Bike extends Vehicle {
    void wheelie() {
        System.out.println("Bike does a wheelie");
    }
}

class Truck extends Vehicle {
    void load() {
        System.out.println("Truck is loaded");
    }
}

public class Downcasting {

    public static void main(String[] args) {
        Vehicle v = new Bike();     // upcast
        // v.wheelie();             // compile error: Vehicle has no wheelie()

        Bike b = (Bike) v;          // downcast: explicit cast needed
        b.wheelie();                // Bike does a wheelie

        // Wrong downcast: compiles, but fails at runtime
        Vehicle v2 = new Truck();
        try {
            Bike wrong = (Bike) v2;
            wrong.wheelie();
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: a Truck is not a Bike");
        }

        // Safe downcast: check with instanceof first
        if (v2 instanceof Truck) {
            Truck t = (Truck) v2;
            t.load();               // Truck is loaded
        }

        // Pattern matching (since Java 16): check and cast in one step
        Vehicle[] vehicles = { new Bike(), new Truck(), new Vehicle() };
        for (Vehicle x : vehicles) {
            if (x instanceof Bike bike) {
                bike.wheelie();
            } else if (x instanceof Truck truck) {
                truck.load();
            } else {
                x.start();
            }
        }
        // Bike does a wheelie
        // Truck is loaded
        // Vehicle started

        System.out.println(v2 instanceof Vehicle); // true (a Truck is a Vehicle)
        System.out.println(v instanceof Truck);    // false
    }
}
