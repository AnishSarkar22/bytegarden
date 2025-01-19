// Rotate the elements of an array to the right by one position and the last element to the first position.
package arrays.examples;

public class RotateArray {

    public static void rotateRight(float[] arr, int n) {
        // Check if the array is valid and has more than one element
        if (arr == null || n <= 1) {
            return;
        }

        // Store the last element temporarily
        float lastElement = arr[n - 1];

        // Shift elements to the right
        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        // Move the last element to the first position
        arr[0] = lastElement;
    }

    public static void main(String[] args) {
        // Example array
        float[] array = { 5.8f, 2.6f, 9.1f, 3.4f, 7.0f };

        // Number of elements in the array
        int size = array.length;

        // Call the rotateRight function
        rotateRight(array, size);

        // Print the rotated array
        for (float value : array) {
            System.out.print(value + "  ");
        }
    }
}