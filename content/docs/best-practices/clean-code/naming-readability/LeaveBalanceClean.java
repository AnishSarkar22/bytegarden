// Shows the same logic where the names carry the intent, so only the "why" needs a comment.
public class LeaveBalanceClean {
    public double calculateRemainingLeave(
            int totalAnnualLeave,
            int daysUsed,
            int sickDaysUsed,
            boolean hasDoctorNoteExemption) {
        double remainingLeave = totalAnnualLeave - daysUsed;
        if (!hasDoctorNoteExemption) {
            remainingLeave -= sickDaysUsed;
        }
        // Policy: an overdrawn balance is reported as zero, never as a negative number
        return Math.max(remainingLeave, 0);
    }

    public static void main(String[] args) {
        LeaveBalanceClean leave = new LeaveBalanceClean();
        System.out.println(leave.calculateRemainingLeave(25, 10, 3, false)); // 12.0
        System.out.println(leave.calculateRemainingLeave(25, 10, 3, true));  // 15.0
        System.out.println(leave.calculateRemainingLeave(5, 10, 3, false));  // 0.0
    }
}
