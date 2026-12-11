// Shows a swallowed exception and stale comments: the failure leaves no trace to debug from.
public class PaymentServiceBad {
    // processes payment for merchant - old flow, may need update for new gateway
    // updated by someone in 2023 to handle retry - see ticket #4521
    public void processPayment(String merchantId, double amount) {
        try {
            chargeGateway(merchantId, amount);
            System.out.println("Payment processed");
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
    }

    private void chargeGateway(String merchantId, double amount) throws Exception {
        if (merchantId == null || merchantId.isBlank()) {
            throw new Exception("bad merchant");
        }
        if (amount <= 0) {
            throw new Exception("bad amount");
        }
        if (merchantId.startsWith("ERR")) {
            throw new RuntimeException("Gateway timeout: connection refused at 10.0.0.1:8443");
        }
        System.out.println("Charged " + amount + " for merchant " + merchantId);
    }

    public static void main(String[] args) {
        new PaymentServiceBad().processPayment("ERR_MERCHANT_42", 150.0);
        System.out.println("(the program carries on as if nothing happened)");
    }
}
