// bubble sort algorithm implementation in Java

public class BubbleSort {
    /**
     * Sorts an array using bubble sort algorithm
     * @param arr Array to be sorted
     */
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Utility method to print array
     * @param arr Array to be printed
     */
    static void printArray(int[] arr) {
        for (int element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {3, 60, 35, 2, 45, 320, 5};
        
        System.out.println("Array Before Bubble Sort: ");
        printArray(arr);
        
        bubbleSort(arr);
        System.out.println("");
        System.out.println("Array After Bubble Sort: ");
        printArray(arr);
    }
}