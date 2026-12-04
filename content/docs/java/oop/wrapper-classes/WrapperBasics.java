// Wrapper classes: autoboxing, unboxing, helper methods, null and collections
import java.util.ArrayList;

public class WrapperBasics {
    public static void main(String[] args) {
        int primitive = 10;
        Integer boxed = primitive;           // autoboxing: int -> Integer
        int back = boxed;                    // unboxing: Integer -> int
        System.out.println(boxed + " " + back);       // 10 10

        Integer sum = boxed + 5;             // unboxed, added, boxed again
        System.out.println(sum);                       // 15

        // Text to numbers and back
        int n = Integer.parseInt("42");      // returns an int
        Integer m = Integer.valueOf("42");   // returns an Integer
        double d = Double.parseDouble("3.5");
        String s = Integer.toString(255);
        System.out.println(n + 1);                     // 43
        System.out.println(m + 1);                     // 43
        System.out.println(d * 2);                     // 7.0
        System.out.println(s + "!");                   // 255!

        // Constants and helper methods
        System.out.println(Integer.MAX_VALUE);         // 2147483647
        System.out.println(Integer.MIN_VALUE);         // -2147483648
        System.out.println(Character.isDigit('7'));    // true
        System.out.println(Character.toUpperCase('a')); // A
        System.out.println(Integer.toBinaryString(10)); // 1010

        // A wrapper can be null, a primitive can't
        Integer notSet = null;
        System.out.println(notSet);                    // null

        // Collections hold objects only: ArrayList<int> doesn't compile
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(90);                       // autoboxing
        marks.add(75);
        int first = marks.get(0);            // unboxing
        System.out.println(marks + " first=" + first); // [90, 75] first=90
    }
}
