// An abstract Car: abstract methods, a constructor, a normal method that calls an abstract one, and a half-finished child
abstract class Car {
    String name;

    // An abstract class can have a constructor: the child calls it with super(...)
    Car(String name) {
        this.name = name;
        System.out.println("Car constructor sets the name");
    }

    abstract void drive(); // every car must drive, but Car doesn't know how

    abstract void fly();   // every car must fly too (in this example)

    void playMusic() {     // a normal method: every child gets it for free
        System.out.println(name + " is playing music");
    }

    // A normal method calling an abstract one: the child's drive() runs
    void startTrip() {
        playMusic();
        drive();
    }
}

// Writes drive() but not fly(), so it's still unfinished and must be abstract too
abstract class SmallCar extends Car {
    SmallCar(String name) {
        super(name);
        System.out.println("SmallCar constructor");
    }

    @Override
    void drive() {
        System.out.println(name + " is driving");
    }
}

// Writes the last missing method, fly(), so it's finished: a concrete class
class FlyingCar extends SmallCar {
    FlyingCar(String name) {
        super(name);
        System.out.println("FlyingCar constructor");
    }

    @Override
    void fly() {
        System.out.println(name + " is flying");
    }
}

public class AbstractCar {
    public static void main(String[] args) {
        // Car c1 = new Car("Plain");         // error: Car is abstract; cannot be instantiated
        // SmallCar c2 = new SmallCar("Tiny"); // error: SmallCar is abstract; cannot be instantiated

        Car car = new FlyingCar("Zippy"); // a Car reference to a finished car
        // Car constructor sets the name
        // SmallCar constructor
        // FlyingCar constructor

        car.startTrip();
        // Zippy is playing music
        // Zippy is driving

        car.fly(); // Zippy is flying
    }
}
