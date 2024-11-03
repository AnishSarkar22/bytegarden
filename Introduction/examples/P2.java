/*
Find the number of D, C, B and A grades for the last test on informatics, where n students from a class have successfully passed the test. 
 
The program gets number n as the first line of input. This means there will be n number of grades. Then the program gets the grades themselves, each on a new line. 

Create a program to count the the occurrence of each grade and output four numbers in a single line: the number of D, C, B, and A grades (in that order), separated by blank space characters.
 */

 package introduction.examples;

 import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read the number of students (n)
        int n = scanner.nextInt();
        scanner.nextLine();  // Consume the newline character after the integer input
        
        // Initialize counters for each grade
        int countD = 0;
        int countC = 0;
        int countB = 0;
        int countA = 0;
        
        // Loop to read each grade and count occurrences
        for (int i = 0; i < n; i++) {
            String grade = scanner.nextLine();
            if ("A".equals(grade)) {
                countA++;
            }
            else if ("B".equals(grade)) {
                countB++;
            }
            else if ("C".equals(grade)) {
                countC++;
            }
            else if ("D".equals(grade)) {
                countD++;
            }   
        }
        
        // Output the counts in the required order: D, C, B, A
        System.out.println(countD + " " + countC + " " + countB + " " + countA);
        
        scanner.close();
    }
}
