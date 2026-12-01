// Upcasting: a child object through a parent reference (implicit and always safe)
class Bird {
    void eat() {
        System.out.println("Bird is eating");
    }

    void sound() {
        System.out.println("Bird makes a sound");
    }
}

class Parrot extends Bird {
    @Override
    void sound() {
        System.out.println("Parrot squawks");
    }

    void talk() {
        System.out.println("Parrot says hello");
    }
}

class Crow extends Bird {
    @Override
    void sound() {
        System.out.println("Crow caws");
    }
}

public class Upcasting {

    // Accepts any Bird, so it works for Parrot, Crow and any future subclass
    static void makeNoise(Bird b) {
        b.sound();
    }

    public static void main(String[] args) {
        Parrot p = new Parrot();
        Bird b = p;               // upcast: no cast needed

        b.eat();                  // Bird is eating (inherited)
        b.sound();                // Parrot squawks (object type decides the version)
        // b.talk();              // compile error: Bird has no talk()

        makeNoise(new Parrot());  // Parrot squawks (upcast when passing the argument)
        makeNoise(new Crow());    // Crow caws

        System.out.println(b == p); // true (same object, only the reference type differs)
    }
}
