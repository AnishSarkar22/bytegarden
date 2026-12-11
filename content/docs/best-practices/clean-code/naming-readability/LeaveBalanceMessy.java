// Shows code that works but hides its intent behind short names and a comment.
public class LeaveBalanceMessy {
    public double calc(int a, int b, int c, boolean f) {
        double d;
        if (f) {
            d = a - b;
        } else {
            d = a - b - c;
        }
        // adjust for min
        if (d < 0) d = 0;
        return d;
    }

    public static void main(String[] args) {
        LeaveBalanceMessy leave = new LeaveBalanceMessy();
        System.out.println(leave.calc(25, 10, 3, false)); // 12.0
        System.out.println(leave.calc(25, 10, 3, true));  // 15.0
        System.out.println(leave.calc(5, 10, 3, false));  // 0.0
    }
}
