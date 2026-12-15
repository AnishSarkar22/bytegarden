// Two behavioural patterns in miniature: Strategy swaps an algorithm, Observer notifies listeners.
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class StrategyAndObserver {
    public static void main(String[] args) {
        // Strategy: the checkout does not know how the discount is computed
        Checkout regular = new Checkout(price -> price);
        Checkout sale = new Checkout(price -> price * 0.8);
        System.out.println(regular.total(200)); // 200.0
        System.out.println(sale.total(200));    // 160.0

        // Observer: the thermostat does not know who is listening
        Thermostat thermostat = new Thermostat();
        thermostat.subscribe(t -> System.out.println("Display: " + t));
        thermostat.subscribe(t -> System.out.println("Logger: " + t));
        thermostat.set(21);
    }
}

interface DiscountStrategy {
    double apply(double price);
}

class Checkout {
    private final DiscountStrategy strategy;

    Checkout(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    double total(double price) {
        return strategy.apply(price);
    }
}

class Thermostat {
    private final List<Consumer<Integer>> observers = new ArrayList<>();

    void subscribe(Consumer<Integer> observer) {
        observers.add(observer);
    }

    void set(int temperature) {
        for (Consumer<Integer> observer : observers) {
            observer.accept(temperature);
        }
    }
}
