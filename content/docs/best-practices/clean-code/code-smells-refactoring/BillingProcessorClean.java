// Shows the same behaviour after Introduce Parameter Object, Extract Method and removing the duplication.
record BillingRequest(String name, String email, double amount, String customerType, int day, int month, int year) {
    String date() {
        return day + "/" + month + "/" + year;
    }
}

public class BillingProcessorClean {
    public void process(BillingRequest request) {
        if (!isValid(request)) return;
        double total = request.amount() + calculateFee(request);
        System.out.println("Sending invoice to " + request.email() + " for " + request.name());
        System.out.println("Amount: " + total + " | Date: " + request.date());
        System.out.println("Saved: " + request.name() + "," + request.email() + "," + total + "," + request.date());
    }

    public void processRefund(BillingRequest request) {
        if (!isValid(request)) return;
        double refund = request.amount() - calculateFee(request);
        System.out.println("Refund issued to " + request.email() + " for " + request.name() + " Amount: " + refund);
    }

    private boolean isValid(BillingRequest request) {
        boolean valid = request.name() != null && !request.name().isEmpty()
                && request.email() != null && request.email().contains("@")
                && request.amount() > 0;
        if (!valid) System.out.println("error");
        return valid;
    }

    private double calculateFee(BillingRequest request) {
        double feeRate = switch (request.customerType()) {
            case "BASIC" -> 0.02;
            case "PREMIUM" -> 0.015;
            case "ENTERPRISE" -> 0.01;
            default -> 0.025;
        };
        return request.amount() * feeRate;
    }

    public static void main(String[] args) {
        BillingProcessorClean billing = new BillingProcessorClean();
        billing.process(new BillingRequest("Asha", "asha@example.com", 1000, "PREMIUM", 5, 3, 2026));
        billing.processRefund(new BillingRequest("Asha", "asha@example.com", 1000, "PREMIUM", 5, 3, 2026));
        billing.process(new BillingRequest("Ravi", "no-at-sign", 500, "BASIC", 5, 3, 2026));
    }
}
