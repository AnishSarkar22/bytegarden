// Shows several smells at once: long parameter list, duplicate code, long method, if-else on a type code.
public class BillingProcessorSmelly {
    public void process(String n, String e, double a, String c, int day, int month, int year) {
        // validate
        if (n == null || n.isEmpty()) { System.out.println("error"); return; }
        if (e == null || !e.contains("@")) { System.out.println("error"); return; }
        if (a <= 0) { System.out.println("error"); return; }
        // calculate
        double fee;
        if (c.equals("BASIC")) { fee = a * 0.02; }
        else if (c.equals("PREMIUM")) { fee = a * 0.015; }
        else if (c.equals("ENTERPRISE")) { fee = a * 0.01; }
        else { fee = a * 0.025; }
        double total = a + fee;
        // email (simulated)
        System.out.println("Sending invoice to " + e + " for " + n);
        System.out.println("Amount: " + total + " | Date: " + day + "/" + month + "/" + year);
        // save (simulated)
        System.out.println("Saved: " + n + "," + e + "," + total + "," + day + "/" + month + "/" + year);
    }

    public void processRefund(String n, String e, double a, String c, int day, int month, int year) {
        if (n == null || n.isEmpty()) { System.out.println("error"); return; }
        if (e == null || !e.contains("@")) { System.out.println("error"); return; }
        if (a <= 0) { System.out.println("error"); return; }
        double fee;
        if (c.equals("BASIC")) { fee = a * 0.02; }
        else if (c.equals("PREMIUM")) { fee = a * 0.015; }
        else if (c.equals("ENTERPRISE")) { fee = a * 0.01; }
        else { fee = a * 0.025; }
        double refund = a - fee;
        System.out.println("Refund issued to " + e + " for " + n + " Amount: " + refund);
    }

    public static void main(String[] args) {
        BillingProcessorSmelly billing = new BillingProcessorSmelly();
        billing.process("Asha", "asha@example.com", 1000, "PREMIUM", 5, 3, 2026);
        billing.processRefund("Asha", "asha@example.com", 1000, "PREMIUM", 5, 3, 2026);
        billing.process("Ravi", "no-at-sign", 500, "BASIC", 5, 3, 2026);
    }
}
