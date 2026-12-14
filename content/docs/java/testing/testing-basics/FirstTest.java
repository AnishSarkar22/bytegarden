// Testing in plain Java, no library: run a method with known inputs and compare to the expected answer
class NumberUtils {
    // Bug: for a negative odd number, n % 2 is -1, not 1
    static boolean isOdd(int n) {
        return n % 2 == 1;
    }
}

public class FirstTest {
    static int passed = 0;
    static int failed = 0;

    // One check: compare what we expected with what the method actually returned
    static void check(String name, boolean expected, boolean actual) {
        if (expected == actual) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        check("isOdd(3)", true, NumberUtils.isOdd(3));    // PASS isOdd(3)
        check("isOdd(4)", false, NumberUtils.isOdd(4));   // PASS isOdd(4)
        check("isOdd(0)", false, NumberUtils.isOdd(0));   // PASS isOdd(0)
        check("isOdd(-3)", true, NumberUtils.isOdd(-3));  // FAIL isOdd(-3): expected true but got false

        System.out.println(passed + " passed, " + failed + " failed"); // 3 passed, 1 failed
    }
}
