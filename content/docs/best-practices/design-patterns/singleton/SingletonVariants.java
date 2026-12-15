// The four Singleton implementations, plus what serialisation and reflection do to them.
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;

public class SingletonVariants {

    // 1. Eager: created when the class is initialised
    static class Eager implements Serializable {
        private static final Eager INSTANCE = new Eager();
        private Eager() {}
        static Eager getInstance() { return INSTANCE; }
    }

    // 2. Double-checked locking: lazy, and volatile is required
    static class Dcl {
        private static volatile Dcl instance;
        private Dcl() {}
        static Dcl getInstance() {
            Dcl local = instance;                 // one volatile read on the fast path
            if (local == null) {
                synchronized (Dcl.class) {
                    local = instance;
                    if (local == null) {
                        instance = local = new Dcl();
                    }
                }
            }
            return local;
        }
    }

    // 3. Initialisation-on-demand holder: lazy, no lock, no volatile
    static class Holder {
        private Holder() {}
        private static class Lazy {
            static final Holder INSTANCE = new Holder(); // runs when Lazy is first used
        }
        static Holder getInstance() { return Lazy.INSTANCE; }
    }

    // 4. Enum: the JVM guarantees one instance
    enum EnumSingleton { INSTANCE }

    @SuppressWarnings("unchecked")
    static <T> T roundTrip(T value) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(value);
        }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            return (T) in.readObject();
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(Eager.getInstance() == Eager.getInstance());   // true
        System.out.println(Dcl.getInstance() == Dcl.getInstance());       // true
        System.out.println(Holder.getInstance() == Holder.getInstance()); // true
        System.out.println(EnumSingleton.INSTANCE == EnumSingleton.INSTANCE); // true

        // Serialisation: a Serializable class without readResolve() gets a second instance
        Eager copy = roundTrip(Eager.getInstance());
        System.out.println("Eager survives serialisation: " + (copy == Eager.getInstance()));
        EnumSingleton enumCopy = roundTrip(EnumSingleton.INSTANCE);
        System.out.println("Enum survives serialisation: " + (enumCopy == EnumSingleton.INSTANCE));

        // Reflection: a private constructor can be forced open, an enum constructor cannot
        Constructor<Eager> eagerConstructor = Eager.class.getDeclaredConstructor();
        eagerConstructor.setAccessible(true);
        System.out.println("Eager via reflection is a new object: "
                + (eagerConstructor.newInstance() != Eager.getInstance()));
        try {
            Constructor<EnumSingleton> enumConstructor =
                    EnumSingleton.class.getDeclaredConstructor(String.class, int.class);
            enumConstructor.setAccessible(true);
            enumConstructor.newInstance("INSTANCE", 1);
        } catch (Exception e) {
            System.out.println("Enum via reflection: " + e.getMessage());
        }

        // The JDK example
        Runtime runtime = Runtime.getRuntime();
        System.out.println("Same Runtime: " + (runtime == Runtime.getRuntime())); // true
    }
}
