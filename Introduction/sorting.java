// Write a program that reads three integers and checks if they are in non-decreasing order (i.e. in ascending order) or not. The program should print true if they are sorted in non-decreasing order, otherwise, it should print false.
package introduction;

import java.util.Scanner;

class Sorting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read the three integers
        int h1 = scanner.nextInt();
        int h2 = scanner.nextInt();
        int h3 = scanner.nextInt();
        
        h1=100;
        h2=300;
        h3=123;
        // Close the scanner after reading the integers
        scanner.close();
        
        // Check if they are in non-increasing order
        System.out.println(((h1 >= h2) && (h2 >= h3)) ? "true" : (h1 == h2 || h2 == h3) ? "true" : "false");
    }
}
