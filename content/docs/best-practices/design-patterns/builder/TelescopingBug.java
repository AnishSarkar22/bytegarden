// The telescoping-constructor bug: two Strings swapped at the call site still compile and run.
public class TelescopingBug {
    public static void main(String[] args) {
        // intended: customerId = "CUST-1", projectId = "PROJ-9"
        Order order = new Order("PROJ-9", "CUST-1", "EUR", "SAVE10", "express", "gift");
        System.out.println(order); // Order[customerId=PROJ-9, projectId=CUST-1, ...]  <- silently wrong
    }
}

class Order {
    private final String customerId;
    private final String projectId;
    private final String currency;
    private final String coupon;
    private final String shipping;
    private final String notes;

    Order(String customerId, String projectId, String currency,
          String coupon, String shipping, String notes) {
        this.customerId = customerId;
        this.projectId = projectId;
        this.currency = currency;
        this.coupon = coupon;
        this.shipping = shipping;
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Order[customerId=" + customerId + ", projectId=" + projectId + ", currency=" + currency
                + ", coupon=" + coupon + ", shipping=" + shipping + ", notes=" + notes + "]";
    }
}
