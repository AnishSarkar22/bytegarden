import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

// Runs a reader's program in the browser playground: feeds the Input box to System.in,
// calls the program's main with the Arguments field, and trims the launcher's own frames
// from stack traces.
// Usage: BytegardenRunner <stdin file> <main class> [args...]
public class BytegardenRunner {
    public static void main(String[] args) throws Exception {
        System.setIn(new FileInputStream(args[0]));
        try {
            String[] programArgs = Arrays.copyOfRange(args, 2, args.length);
            Class.forName(args[1]).getMethod("main", String[].class).invoke(null, (Object) programArgs);
        } catch (InvocationTargetException e) {
            Throwable t = e.getCause();
            trim(t);
            System.out.flush();
            System.err.print("Exception in thread \"main\" ");
            t.printStackTrace();
            System.exit(1);
        }
    }

    private static void trim(Throwable t) {
        for (; t != null; t = t.getCause()) {
            StackTraceElement[] st = t.getStackTrace();
            int end = st.length;
            for (int i = 0; i < st.length; i++) {
                String c = st[i].getClassName();
                if (c.startsWith("java.lang.invoke.") || c.startsWith("jdk.internal.reflect.")
                        || c.equals("java.lang.reflect.Method") || c.equals("BytegardenRunner")) {
                    end = i;
                    break;
                }
            }
            t.setStackTrace(Arrays.copyOf(st, end));
        }
    }
}
