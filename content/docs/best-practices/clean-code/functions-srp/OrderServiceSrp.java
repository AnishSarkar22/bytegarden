// Shows the same order logic split so processOrder() reads as a list of steps.
import java.util.List;

public class OrderServiceSrp {
    public void processOrder(String customerId, List<String> itemIds, List<Double> prices, String couponCode) {
        validateOrder(customerId, itemIds, prices);
        double subtotal = calculateSubtotal(prices);
        double discount = calculateDiscount(subtotal, couponCode);
        double total = calculateTotal(subtotal, discount);
        notifyCustomer(customerId, itemIds.size(), total);
        saveOrder(customerId, total);
    }

    private void validateOrder(String customerId, List<String> itemIds, List<Double> prices) {
        if (customerId == null || customerId.isBlank()) throw new IllegalArgumentException("Customer ID required");
        if (itemIds == null || itemIds.isEmpty()) throw new IllegalArgumentException("Order must have items");
        if (itemIds.size() != prices.size()) throw new IllegalArgumentException("Items and prices must match");
        if (prices.stream().anyMatch(price -> price < 0)) throw new IllegalArgumentException("Price cannot be negative");
    }

    private double calculateSubtotal(List<Double> prices) {
        return prices.stream().mapToDouble(Double::doubleValue).sum();
    }

    private double calculateDiscount(double subtotal, String couponCode) {
        if (couponCode == null) return 0;
        return switch (couponCode) {
            case "SAVE10" -> subtotal * 0.10;
            case "SAVE20" -> subtotal * 0.20;
            case "HALFOFF" -> subtotal * 0.50;
            default -> 0;
        };
    }

    private double calculateTotal(double subtotal, double discount) {
        double discountedSubtotal = subtotal - discount;
        double tax = discountedSubtotal * 0.18;
        return discountedSubtotal + tax;
    }

    private void notifyCustomer(String customerId, int itemCount, double total) {
        System.out.println("Order confirmed for customer: " + customerId);
        System.out.println("Items: " + itemCount + " | Total: " + total);
    }

    private void saveOrder(String customerId, double total) {
        System.out.println("Saving order: customerId=" + customerId + ", total=" + total);
    }

    public static void main(String[] args) {
        new OrderServiceSrp().processOrder("C-101", List.of("book", "pen"), List.of(200.0, 100.0), "SAVE10");
    }
}
