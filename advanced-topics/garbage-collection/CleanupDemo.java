// Shows that try-with-resources closes a resource at a known point, unlike the garbage collector
class Connection implements AutoCloseable {
    private final String name;

    Connection(String name) {
        this.name = name;
        System.out.println("open " + name);
    }

    void send(String msg) {
        System.out.println(name + " sends " + msg);
    }

    @Override
    public void close() {
        System.out.println("close " + name);
    }
}

public class CleanupDemo {
    public static void main(String[] args) {
        try (Connection c = new Connection("db")) {
            c.send("query");
        } // close() runs here, even if an exception is thrown
        System.out.println("after try");
    }
}
