// program to demonstrate method overriding
package methods;

public class Overriding {
    public static void main(String[] args) {
        Animal myDog = new Dog();
        myDog.sound();
    }
}

class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}