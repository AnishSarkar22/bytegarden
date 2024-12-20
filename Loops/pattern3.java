package loops;

public class Pattern3 {

    public static void main(String[] args) {
        printPattern1();
        System.out.println();
        printPattern2();
    }

    // Pattern 1: Print a right-angled triangle of stars
    public static void printPattern1() {
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j < 5; j++) {
                if (i <= j)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }

    // Pattern 2: Print an inverted right-angled triangle of stars
    public static void printPattern2() {
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j < 5; j++) {
                if (i + j > 5)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}