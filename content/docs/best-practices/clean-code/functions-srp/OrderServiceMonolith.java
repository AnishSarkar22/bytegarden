// Shows one method that validates, prices, notifies and saves, with its validation spread over two places.
import java.util.List;

public class OrderServiceMonolith {
    public void processOrder(String customerId, List<String> itemIds, List<Double> prices, String couponCode) {
        // validate
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID required");
        }
        if (itemIds == null || itemIds.isEmpty()) {
            throw new IllegalArgumentException("Order must have items");
        }
        if (itemIds.size() != prices.size()) {
            throw new IllegalArgumentException("Items and prices must match");
        }
        // calculate subtotal
        double subtotal = 0;
        for (int i = 0; i < prices.size(); i++) {
            if (prices.get(i) < 0) throw new IllegalArgumentException("Price cannot be negative");
            subtotal += prices.get(i);
        }
        // apply coupon
        double discount = 0;
        if (couponCode != null) {
            if (couponCode.equals("SAVE10")) discount = subtotal * 0.10;
            else if (couponCode.equals("SAVE20")) discount = subtotal * 0.20;
            else if (couponCode.equals("HALFOFF")) discount = subtotal * 0.50;
        }
        double discountedSubtotal = subtotal - discount;
        // apply tax
        double tax = discountedSubtotal * 0.18;
        double total = discountedSubtotal + tax;
        // notify
        System.out.println("Order confirmed for customer: " + customerId);
        System.out.println("Items: " + itemIds.size() + " | Total: " + total);
        // save
        System.out.println("Saving order: customerId=" + customerId + ", total=" + total);
    }

    public static void main(String[] args) {
        new OrderServiceMonolith().processOrder("C-101", List.of("book", "pen"), List.of(200.0, 100.0), "SAVE10");
    }
}
