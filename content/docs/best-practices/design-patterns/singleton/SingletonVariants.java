// The four Singleton implementations. Each one hands out the same object every time.
public class SingletonVariants {

    // 1. Eager: created when the class is loaded
    static class Eager {
        private static final Eager INSTANCE = new Eager();
        private Eager() {}
        static Eager getInstance() { return INSTANCE; }
    }

    // 2. Double-checked locking: lazy, and volatile is required
    static class Dcl {
        private static volatile Dcl instance;
        private Dcl() {}
        static Dcl getInstance() {
            Dcl local = instance;                 // no lock when it already exists
            if (local == null) {
                synchronized (Dcl.class) {
                    local = instance;             // check again, now under the lock
                    if (local == null) {
                        instance = local = new Dcl();
                    }
                }
            }
            return local;
        }
    }

    // 3. Holder idiom: lazy, no lock, no volatile
    static class Holder {
        private Holder() {}
        private static class Lazy {
            static final Holder INSTANCE = new Holder(); // created when Lazy is first used
        }
        static Holder getInstance() { return Lazy.INSTANCE; }
    }

    // 4. Enum: the JVM guarantees one instance
    enum EnumSingleton { INSTANCE }

    public static void main(String[] args) {
        System.out.println(Eager.getInstance() == Eager.getInstance());       // true
        System.out.println(Dcl.getInstance() == Dcl.getInstance());           // true
        System.out.println(Holder.getInstance() == Holder.getInstance());     // true
        System.out.println(EnumSingleton.INSTANCE == EnumSingleton.INSTANCE); // true

        // The JDK example
        System.out.println(Runtime.getRuntime() == Runtime.getRuntime());     // true
    }
}
