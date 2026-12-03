// Changing an element changes the shared array; reassigning a variable or joining arrays makes a new one

import java.util.Arrays;

public class ArrayReferences {
    static void change(int[] x) {
        x[0] = 99;               // changes the caller's array
        x = new int[]{7, 7};     // only changes the local x
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};

        // 1. Two variables, one array
        int[] alias = a;         // copies the reference, not the array
        alias[1] = 50;
        System.out.println("a after alias[1] = 50: " + Arrays.toString(a)); // a after alias[1] = 50: [1, 50, 3]

        // 2. Reassigning a variable points it at a new array; the old one is untouched
        a = new int[]{8, 9};
        System.out.println("a: " + Arrays.toString(a));         // a: [8, 9]
        System.out.println("alias: " + Arrays.toString(alias)); // alias: [1, 50, 3]

        // 3. Passing to a method: element changes are visible, reassignment is not
        change(alias);
        System.out.println("alias after change(): " + Arrays.toString(alias)); // alias after change(): [99, 50, 3]

        // 4. Joining: there is no + for arrays, so build a third array and copy both in
        int[] b = {4, 5};
        int[] joined = new int[alias.length + b.length];
        System.arraycopy(alias, 0, joined, 0, alias.length);
        System.arraycopy(b, 0, joined, alias.length, b.length);
        joined[0] = 100;         // a copy: alias and b don't change
        System.out.println("joined: " + Arrays.toString(joined)); // joined: [100, 50, 3, 4, 5]
        System.out.println("alias: " + Arrays.toString(alias));   // alias: [99, 50, 3]
    }
}
