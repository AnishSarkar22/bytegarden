// Decorator: stackable features, why order matters, and the broken-chain bug.
public class DecoratorDemo {
    public static void main(String[] args) {
        System.out.println("-- Logging(Compression(file)) --");
        new LoggingWriter(new CompressingWriter(new FileDataWriter())).write("hello hello hello");

        System.out.println("-- Compression(Logging(file)) --");
        new CompressingWriter(new LoggingWriter(new FileDataWriter())).write("hello hello hello");

        System.out.println("-- All three stacked --");
        new LoggingWriter(new CompressingWriter(new EncryptingWriter(new FileDataWriter())))
                .write("report");

        System.out.println("-- Broken chain: the decorator forgets to delegate --");
        new BrokenWriter(new FileDataWriter()).write("important data"); // nothing is ever written
        System.out.println("(no 'File got' line above: the data was silently lost)");
    }
}

interface DataWriter {                       // Component
    void write(String data);
}

class FileDataWriter implements DataWriter { // ConcreteComponent
    public void write(String data) {
        System.out.println("File got: " + data);
    }
}

abstract class WriterDecorator implements DataWriter { // Decorator
    protected final DataWriter wrapped;

    WriterDecorator(DataWriter wrapped) {
        this.wrapped = wrapped;
    }
}

class LoggingWriter extends WriterDecorator {          // ConcreteDecorator
    LoggingWriter(DataWriter wrapped) { super(wrapped); }

    public void write(String data) {
        System.out.println("LOG: writing '" + data + "'");
        wrapped.write(data);
    }
}

class CompressingWriter extends WriterDecorator {
    CompressingWriter(DataWriter wrapped) { super(wrapped); }

    public void write(String data) {
        wrapped.write("compressed(" + data + ")");
    }
}

class EncryptingWriter extends WriterDecorator {
    EncryptingWriter(DataWriter wrapped) { super(wrapped); }

    public void write(String data) {
        wrapped.write("encrypted(" + data + ")");
    }
}

class BrokenWriter extends WriterDecorator {
    BrokenWriter(DataWriter wrapped) { super(wrapped); }

    public void write(String data) {
        System.out.println("LOG: writing '" + data + "'");
        // forgot: wrapped.write(data);
    }
}
