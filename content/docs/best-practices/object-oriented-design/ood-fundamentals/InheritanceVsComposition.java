// Inheritance models "is a", composition models "has a".
import java.util.ArrayList;
import java.util.List;

public class InheritanceVsComposition {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 4);
        Bike bike = new Bike("Yamaha", "MT-07", "Sport");
        System.out.println(car.describe());  // Toyota Corolla, 4 doors
        System.out.println(bike.describe()); // Yamaha MT-07, Sport

        Library library = new Library();
        library.add(new Book("1984", "George Orwell"));
        library.add(new Book("To Kill a Mockingbird", "Harper Lee"));
        library.list();
    }
}

class Vehicle {
    protected final String make;
    protected final String model;

    Vehicle(String make, String model) {
        this.make = make;
        this.model = model;
    }
}

class Car extends Vehicle {
    private final int doors;

    Car(String make, String model, int doors) {
        super(make, model);
        this.doors = doors;
    }

    String describe() {
        return make + " " + model + ", " + doors + " doors";
    }
}

class Bike extends Vehicle {
    private final String type;

    Bike(String make, String model, String type) {
        super(make, model);
        this.type = type;
    }

    String describe() {
        return make + " " + model + ", " + type;
    }
}

record Book(String title, String author) {}

class Library {
    private final List<Book> books = new ArrayList<>();

    void add(Book book) {
        books.add(book);
    }

    void list() {
        for (Book book : books) {
            System.out.println(book.title() + " by " + book.author());
        }
    }
}
