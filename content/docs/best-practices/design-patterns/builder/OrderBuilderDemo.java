// Bloch's Builder: required fields in the Builder constructor, optional ones as named methods.
public class OrderBuilderDemo {
    public static void main(String[] args) {
        Order order = new Order.Builder("CUST-1", "PROJ-9")
                .currency("EUR")
                .coupon("SAVE10")
                .express(true)
                .build();
        System.out.println(order);

        // Optional fields are named, so they cannot be swapped:
        // new Order.Builder("CUST-1", "PROJ-9").coupon(true);   // does not compile

        // Caveat: two REQUIRED Strings are still positional. This compiles and is wrong:
        Order swapped = new Order.Builder("PROJ-9", "CUST-1").build();
        System.out.println(swapped);

        // build() is where validation lives, so an invalid Order never exists
        try {
            new Order.Builder("", "PROJ-9").build();
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}

final class Order {
    private final String customerId; // required
    private final String projectId;  // required
    private final String currency;   // optional
    private final String coupon;     // optional
    private final boolean express;   // optional

    private Order(Builder b) {
        this.customerId = b.customerId;
        this.projectId = b.projectId;
        this.currency = b.currency;
        this.coupon = b.coupon;
        this.express = b.express;
    }

    static class Builder {
        private final String customerId;
        private final String projectId;
        private String currency = "USD";
        private String coupon = "none";
        private boolean express = false;

        Builder(String customerId, String projectId) {
            this.customerId = customerId;
            this.projectId = projectId;
        }

        Builder currency(String currency) { this.currency = currency; return this; }
        Builder coupon(String coupon) { this.coupon = coupon; return this; }
        Builder express(boolean express) { this.express = express; return this; }

        Order build() {
            if (customerId.isBlank() || projectId.isBlank()) {
                throw new IllegalStateException("customerId and projectId are required");
            }
            return new Order(this);
        }
    }

    @Override
    public String toString() {
        return "Order[customerId=" + customerId + ", projectId=" + projectId + ", currency=" + currency
                + ", coupon=" + coupon + ", express=" + express + "]";
    }
}
