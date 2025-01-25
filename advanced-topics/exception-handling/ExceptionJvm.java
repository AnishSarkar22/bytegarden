// This code demonstrates how Java's JVM handles exception propagation through the call stack.

public class ExceptionJvm {
    public static void main(String[] args) {
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void method1() {
        method2();
    }

    public static void method2() {
        method3();
    }

    public static void method3() {
        // This will cause an ArithmeticException
        int result = 100 / 0;
        System.out.println(result);
    }
}