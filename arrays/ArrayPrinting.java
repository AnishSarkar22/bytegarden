package arrays;
import java.util.Arrays;

public class ArrayPrinting {
    public static void main(String[] args) {
        // 1. Single dimension array
        int[] arr1 = {1, 2, 3, 4, 5};
        System.out.println("Single dimension array:");
        System.out.println(Arrays.toString(arr1));

        // 2. Two-dimensional array
        int[][] arr2 = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("\nTwo-dimensional array:");
        System.out.println(Arrays.deepToString(arr2));

        // 3. Jagged array
        int[][] jagged = new int[3][];
        jagged[0] = new int[]{1, 2};
        jagged[1] = new int[]{3, 4, 5};
        jagged[2] = new int[]{6};
        System.out.println("\nJagged array:");
        System.out.println(Arrays.deepToString(jagged));
    }
}