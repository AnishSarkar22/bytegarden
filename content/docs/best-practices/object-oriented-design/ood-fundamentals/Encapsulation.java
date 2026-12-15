// Encapsulation: private state that can only change through methods that protect the rules.
public class Encapsulation {
    public static void main(String[] args) {
        Car car = new Car();
        car.accelerate(10);
        car.accelerate(2000);  // refused: needs 200 fuel, only 99 left
        car.brake();
        car.refuel(20);
        System.out.println(car); // Speed: 0, Fuel: 119.0
    }
}

class Car {
    private int speed;
    private double fuel = 100.0;

    void accelerate(int amount) {
        double needed = amount * 0.1;
        if (amount <= 0 || needed > fuel) {
            System.out.println("Cannot accelerate by " + amount); // Cannot accelerate by 2000
            return;
        }
        speed += amount;
        fuel -= needed;
    }

    void brake() {
        speed = 0;
    }

    void refuel(double amount) {
        if (amount > 0) {
            fuel += amount;
        }
    }

    @Override
    public String toString() {
        return "Speed: " + speed + ", Fuel: " + fuel;
    }
}
