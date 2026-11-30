// Creates lots of short-lived objects so you can watch the garbage collector with -Xlog:gc
public class GarbageMaker {
    public static void main(String[] args) {
        long total = 0;
        for (int i = 0; i < 2_000; i++) {
            byte[] temp = new byte[100_000]; // becomes garbage at the end of each iteration
            total += temp.length;
        }
        System.out.println("Allocated " + total / 1_000_000 + " MB in total"); // Allocated 200 MB in total
    }
}
