// Wrapper class mistakes: == on wrappers, unboxing null, equals across types, bad number text
public class WrapperPitfalls {
    public static void main(String[] args) {
        // 1. == compares references, and only -128 to 127 are cached
        Integer a = 100, b = 100;
        Integer c = 1000, d = 1000;
        System.out.println(a == b);          // true  (both point to the cached object)
        System.out.println(c == d);          // false (two different objects)
        System.out.println(c.equals(d));     // true  (same value)

        // 2. Unboxing null throws NullPointerException
        Integer missing = null;
        try {
            int x = missing;                 // Java calls missing.intValue() here
            System.out.println(x);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException while unboxing");
        }

        // 3. equals() is false when the wrapper types differ
        Long big = 100L;
        Integer small = 100;
        System.out.println(big.equals(small));   // false (Long vs Integer)
        System.out.println(big.equals(100L));    // true  (Long vs Long)

        // 4. Text that isn't a number
        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());  // For input string: "12a"
        }

        // 5. Wrappers are immutable: ++ makes a new object
        Integer count = 5;
        Integer before = count;
        count++;                             // count now points to a new Integer
        System.out.println(before + " " + count); // 5 6
    }
}
