// == vs equals(): primitives compare values, objects compare references with == and content with equals()
import java.util.Arrays;

public class EqualsVsOperator {
    public static void main(String[] args) {
        int a = 10, b = 10;
        System.out.println(a == b); // true (primitives: the values)

        Integer x = 200;
        Integer y = 200;
        System.out.println(x == y);      // false (two different objects)
        System.out.println(x.equals(y)); // true (same content)
        System.out.println(x.intValue() == y.intValue()); // true (two ints: the values)

        int[] arr1 = {1, 2}, arr2 = {1, 2};
        System.out.println(arr1.equals(arr2));         // false (arrays: same as ==)
        System.out.println(Arrays.equals(arr1, arr2)); // true (compares the elements)

        String s = null;
        System.out.println("x".equals(s)); // false (safe)
        try {
            s.equals("x");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException"); // null on the left
        }
    }
}
