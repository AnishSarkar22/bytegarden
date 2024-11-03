package Loops;

public class pattern1 {

    public static void main(String[] args) {
        printPattern1();
        System.out.println();
        printPattern2();
        System.out.println();
        printPattern3();
        System.out.println();
        printPattern4();
        System.out.println();
        printPattern5();
    }

    // Pattern 1: Print numbers 1 to 5 in each row
    public static void printPattern1() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // Pattern 2: Print the row number 5 times in each row
    public static void printPattern2() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    // Pattern 3: Print the sum of row and column indices
    public static void printPattern3() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print((i + j) + " ");
            }
            System.out.println();
        }
    }

    // Pattern 4: Print incrementing numbers formatted to two digits
    public static void printPattern4() {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                count++;
                System.out.format("%02d ", count);
            }
            System.out.println();
        }
    }

    // Pattern 5: Print incrementing numbers formatted to two digits
    public static void printPattern5() {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                count++;
                System.out.format("%02d ", count);
            }
            System.out.println();
        }
    }
}