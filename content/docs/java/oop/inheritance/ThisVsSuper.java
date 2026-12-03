// this refers to the current object; super refers to the parent part of it

class Animal {
    String name = "animal";

    Animal(String sound) {
        System.out.println("Animal constructor: " + sound);
    }

    void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    String name = "dog";      // same name as the parent's field

    Dog() {
        this("Woof");         // this(...): calls another constructor of Dog
        System.out.println("Dog() done");
    }

    Dog(String sound) {
        super(sound);         // super(...): calls Animal's constructor
        System.out.println("Dog(String) done");
    }

    @Override
    void speak() {
        System.out.println("Dog barks");
    }

    void show() {
        System.out.println(this.name);   // dog    (Dog's field)
        System.out.println(super.name);  // animal (Animal's field)
        this.speak();                    // Dog barks     (Dog's version)
        super.speak();                   // Animal speaks (Animal's version)
    }
}

public class ThisVsSuper {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.show();
    }
}
