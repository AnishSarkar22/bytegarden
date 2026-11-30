// Shows that recursion without a base case fills the stack and throws StackOverflowError
public class StackOverflowDemo {
    static int depth = 0;

    static void recurse() {
        depth++;
        recurse(); // no base case: every call pushes another frame
    }

    public static void main(String[] args) {
        try {
            recurse();
        } catch (StackOverflowError e) {
            // The depth is NOT fixed: it changes with the JVM, platform, stack size (-Xss)
            // and even between runs (e.g. 45444, 44726, 42618 on one machine)
            System.out.println("StackOverflowError after " + depth + " calls");
        }
        System.out.println("Frames were popped, main still runs"); // Frames were popped, main still runs
    }
}
