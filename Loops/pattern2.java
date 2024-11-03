package loops;

public class pattern2 {

    public static void main(String[] args) {
        printPattern1();
        System.out.println();
        printPattern2();
        System.out.println();
        printPattern3();
        System.out.println();
        printPattern4();
    }

    // Pattern 1: Increasing sequence of columns for each row
    public static void printPattern1() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // Pattern 2: Incrementing numbers in an increasing sequence of columns for each row
    public static void printPattern2() {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                count++;
                System.out.print(count + " ");
            }
            System.out.println();
        }
    }

    // Pattern 3: Decreasing sequence of columns for each row
    public static void printPattern3() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i + 1; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // Pattern 4: Incrementing numbers in a decreasing sequence of columns for each row
    public static void printPattern4() {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i + 1; j++) {
                count++;
                System.out.format("%02d", count);
            }
            System.out.println();
        }
    }
}