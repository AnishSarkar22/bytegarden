// Example of "do-while"
package introduction;

import java.util.Scanner;

public class do_while {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int number;

        System.out.println("Enter numbers to sum. To finish, enter 0.");
        
        do {
            System.out.print("Enter a number: ");
            number = scanner.nextInt();
            sum += number;
        } while (number != 0);

        System.out.println("The sum is: " + sum);
        scanner.close();
    }
}