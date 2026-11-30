// Drawbacks of arrays: fixed size, runtime-only bounds checks, and == comparing references

import java.util.Arrays;

public class ArrayDrawbacks {
    public static void main(String[] args) {
        // 1. Fixed size: the length is set once, at creation
        int[] a = {1, 2, 3};
        System.out.println("Length: " + a.length); // Length: 3

        // "Growing" means making a new, bigger array and copying the old one into it
        int[] bigger = Arrays.copyOf(a, 5);
        bigger[3] = 4;
        System.out.println("Copied: " + Arrays.toString(bigger)); // Copied: [1, 2, 3, 4, 0]
        System.out.println("Same array? " + (a == bigger));     // Same array? false

        // 2. A bad index compiles fine and only fails when the line runs
        try {
            a[3] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage()); // Error: Index 3 out of bounds for length 3
        }

        // 3. == and equals() compare references, not contents
        int[] b = {1, 2, 3};
        System.out.println("a == b: " + (a == b));                       // a == b: false
        System.out.println("a.equals(b): " + a.equals(b));               // a.equals(b): false
        System.out.println("Arrays.equals(a, b): " + Arrays.equals(a, b)); // Arrays.equals(a, b): true
    }
}
