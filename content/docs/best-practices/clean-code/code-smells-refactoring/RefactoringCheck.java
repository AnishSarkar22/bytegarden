// Shows a characterization check: compare old and refactored code on many inputs before trusting the refactoring.
public class RefactoringCheck {
    static double feeBefore(String type, double amount) {
        double fee;
        if (type.equals("BASIC")) { fee = amount * 0.02; }
        else if (type.equals("PREMIUM")) { fee = amount * 0.015; }
        else if (type.equals("ENTERPRISE")) { fee = amount * 0.01; }
        else { fee = amount * 0.025; }
        return fee;
    }

    static double feeAfter(String type, double amount) {
        double feeRate = switch (type) {
            case "BASIC" -> 0.02;
            case "PREMIUM" -> 0.015;
            case "ENTERPRISE" -> 0.01;
            default -> 0.025;
        };
        return amount * feeRate;
    }

    public static void main(String[] args) {
        String[] types = {"BASIC", "PREMIUM", "ENTERPRISE", "OTHER", "basic"};
        double[] amounts = {1000, 0.5, 0, -5, 1e9};
        int checked = 0;
        for (String type : types) {
            for (double amount : amounts) {
                if (feeBefore(type, amount) != feeAfter(type, amount)) {
                    System.out.println("BEHAVIOUR CHANGED for " + type + ", " + amount);
                    return;
                }
                checked++;
            }
        }
        System.out.println("Same fee in all " + checked + " cases");
    }
}
