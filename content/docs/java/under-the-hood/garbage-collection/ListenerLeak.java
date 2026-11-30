// Shows a classic Java memory leak: objects stay reachable from a static list after you're done with them
import java.util.ArrayList;
import java.util.List;

class EventBus {
    static final List<Runnable> listeners = new ArrayList<>(); // static = lives as long as the class

    static void register(Runnable listener) {
        listeners.add(listener);
    }

    static void unregister(Runnable listener) {
        listeners.remove(listener);
    }
}

class Screen {
    byte[] image = new byte[10_000]; // pretend each screen holds a large image
    Runnable listener = () -> System.out.println("refresh");

    void open() {
        EventBus.register(listener);
    }

    void close() {
        EventBus.unregister(listener);
    }
}

public class ListenerLeak {
    public static void main(String[] args) {
        // Leaky: screens are opened but never closed
        for (int i = 0; i < 1000; i++) {
            Screen s = new Screen();
            s.open();
        } // every local variable 's' is gone, but each listener (a lambda) is still in the static list
        System.out.println("Listeners after leaky loop: " + EventBus.listeners.size()); // 1000

        EventBus.listeners.clear();

        // Fixed: unregister when done, so nothing keeps the screens reachable
        for (int i = 0; i < 1000; i++) {
            Screen s = new Screen();
            s.open();
            s.close();
        }
        System.out.println("Listeners after fixed loop: " + EventBus.listeners.size()); // 0
    }
}
