// VVIP problem as we have to format float outputs to one decimal place
/* Create a program that analyzes temperature readings stored in an array. The program should accept an integer 'n' for the number of readings, then read 'n' float values as temperatures. Calculate and print the average temperature, the highest temperature, and the count of readings above 30.0°C. Format float outputs to one decimal place.
 */

package codeOrganization;
import java.util.Scanner;

public class TemperatureAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // Declare and initialize the array
        float[] arr = new float[n];
        
        // Read temperature values
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextFloat();
        }

        // Calculate average, highest, and count above 30.0°C
        float max = arr[0];
        int count = 0;
        float sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] > 30.0) {
                count++;
            }

        }
        float avg = sum / arr.length;
        
        // Print results with one decimal place
        // These print are different from normal print code we write
        System.out.printf("Average: %.1f\n", avg);
        System.out.printf("Highest: %.1f\n", max);
        System.out.printf("Above 30.0°C: %d\n", count);
        
        scanner.close();
    }
}
