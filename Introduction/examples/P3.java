/*
 Write a program that prints a part of the sequence 1 2 2 3 3 3 4 4 4 4 5 5 5 5 5 ... (the number is repeated as many times, to what it equals to). The input to the program is a positive integer n: the number of the elements of the sequence the program should print. Output the sequence of numbers, written in a single line, space-separated.

For example, if n = 7, then the program should output 1 2 2 3 3 3 4.
 */

package introduction.examples;

import java.util.Scanner;

public class P3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        int count = 0;
        int n = scanner.nextInt();
        boolean  stopped = false;
        
        for (int i = 1; i <= n && !stopped; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
                count++;
                if (count == n) {
                    stopped = true;
                    break;
                }
            }
            
        }
        scanner.close();
    }
}

/* OR the below solution:

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        for (int i = 0; num > 0; i++) {
            for (int j = i; j < i + i && num > 0; j++, num--) {
                System.out.print(i + " ");
            }
        }
    }
}

 */