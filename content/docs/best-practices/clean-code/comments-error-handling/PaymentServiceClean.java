// Shows a narrow catch that wraps the cause in a domain exception with the merchant, amount and operation.
public class PaymentServiceClean {
    // WARNING: the gateway client is not thread-safe, so do not share it between concurrent requests
    public void processPayment(String merchantId, double amount) {
        try {
            chargeGateway(merchantId, amount);
            System.out.println("Payment processed for merchant: " + merchantId);
        } catch (GatewayException e) {
            throw new PaymentProcessingException(
                    "Payment failed for merchant [" + merchantId + "] amount [" + amount + "]", e);
        }
    }

    private void chargeGateway(String merchantId, double amount) {
        if (merchantId == null || merchantId.isBlank()) {
            throw new IllegalArgumentException("Merchant ID must not be blank");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive, received: " + amount);
        }
        if (merchantId.startsWith("ERR")) {
            throw new GatewayException(
                    "Gateway timeout for merchant [" + merchantId + "]: connection refused at 10.0.0.1:8443");
        }
        System.out.println("Charged " + amount + " for merchant " + merchantId);
    }

    public static void main(String[] args) {
        try {
            new PaymentServiceClean().processPayment("ERR_MERCHANT_42", 150.0);
        } catch (PaymentProcessingException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Cause:  " + e.getCause().getMessage());
            System.out.println("Cause type: " + e.getCause().getClass().getSimpleName());
        }
    }
}

class GatewayException extends RuntimeException {
    GatewayException(String message) {
        super(message);
    }
}

class PaymentProcessingException extends RuntimeException {
    PaymentProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
