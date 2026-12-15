// Abstraction and polymorphism: callers use the Animal type, the runtime picks the behaviour.
import java.util.List;

public class AbstractionPolymorphism {
    public static void main(String[] args) {
        List<Animal> animals = List.of(new Dog(), new Cat());
        for (Animal animal : animals) {
            describe(animal);
        }
    }

    static void describe(Animal animal) {
        System.out.println(animal.name() + " says " + animal.makeSound());
    }
}

abstract class Animal {
    abstract String makeSound();

    String name() {
        return getClass().getSimpleName();
    }
}

class Dog extends Animal {
    @Override
    String makeSound() {
        return "Bark"; // Dog says Bark
    }
}

class Cat extends Animal {
    @Override
    String makeSound() {
        return "Meow"; // Cat says Meow
    }
}
