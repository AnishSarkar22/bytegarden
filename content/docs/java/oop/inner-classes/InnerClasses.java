// The three named kinds of nested class: member inner, static nested and local
public class InnerClasses {
    public static void main(String[] args) {
        Car car = new Car("Swift");

        Car.Engine engine = car.new Engine();   // needs a Car object
        engine.start();                          // Swift engine started

        Car.Specs specs = new Car.Specs();       // no Car object needed
        System.out.println("Wheels: " + specs.wheels); // Wheels: 4

        car.service(3);                          // Swift service due in 3 months
    }
}

class Car {
    private String model;

    Car(String model) {
        this.model = model;
    }

    // Member inner class: each Engine belongs to one Car object
    class Engine {
        void start() {
            System.out.println(model + " engine started");   // reads Car's private field
        }
    }

    // Static nested class: not tied to any Car object, so it can't read model
    static class Specs {
        int wheels = 4;
    }

    void service(int months) {
        // Local inner class: exists only inside this method
        class Reminder {
            void show() {
                // months is never changed, so the class can use it
                System.out.println(model + " service due in " + months + " months");
            }
        }
        new Reminder().show();
    }
}
