// create a class called ArrSequence and write a method called find() to find the longest consecutive elements sequence in an array of integers. Also find its length and print the sequence.

package arrays.examples;

import java.util.Arrays;
import java.util.Scanner;

public class P1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }

        ArrSequence arrseq = new ArrSequence(arr);
        arrseq.find();

        input.close();

    }
}

class ArrSequence {

    private int[] arr;

    public ArrSequence(int[] arr) {
        this.arr = arr;
    }

    public void find() {

        int global = 0;
        int current = 1;
        int end = 0;

        Arrays.sort(this.arr);

        for (int i = 0; i < this.arr.length - 1; i++) {
            if ((arr[i] + 1) == (arr[i + 1])) {
                if (current > global) {
                    global++;
                    end = i + 1;
                }
                current++;
            }

            else {
                current = 1;
            }
        }
        System.err.println("Longest Consecutive Elements Sequence: ");
        for (int i = (end - global); i <= end; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}