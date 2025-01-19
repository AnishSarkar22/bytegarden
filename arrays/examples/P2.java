package arrays.examples;

import java.util.Scanner;

public class P2 {
    public static void rotateRight(int[] arr, int size) {
        int temp1 = arr[0];
        int temp2;
        for (int i = 1; i < size; i++) {
            temp2 = arr[(i + 1) % size];
            arr[(i + 1) % size] = temp1;
            temp1 = temp2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("The size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        rotateRight(arr, size);
        System.out.println("Displaying the array after rotating it right by 1 space\n");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + "    ");
        }

        sc.close();
    }
}
