// Shows that every method call gets its own stack frame with its own local variables
import java.util.List;

public class StackFrameDemo {
    public static void main(String[] args) {
        int x = 10;
        System.out.println("main: x = " + x); // main: x = 10
        first(x);
        System.out.println("main: x = " + x + " (unchanged)"); // main: x = 10 (unchanged)
    }

    static void first(int x) {
        x = x + 5; // changes first's own copy, not main's
        System.out.println("first: x = " + x); // first: x = 15
        second();
        System.out.println("first: second's frame is gone"); // printed after second() returns
    }

    static void second() {
        int y = 99;
        System.out.println("second: y = " + y); // second: y = 99

        // StackWalker (Java 9+) lists the frames currently on this thread's stack, top first
        List<String> callStack = StackWalker.getInstance()
                .walk(frames -> frames.map(StackWalker.StackFrame::getMethodName).toList());
        System.out.println(callStack); // [second, first, main]
    }
}
