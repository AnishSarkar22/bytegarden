// Shows the VIP requirement as a one-line change in the step list.
import java.util.List;

record Customer(String id, boolean isVip) {}

public class OrderServiceVip {
    public void processOrder(Customer customer, List<String> itemIds, List<Double> prices, String couponCode) {
        if (!customer.isVip()) validateOrder(customer.id(), itemIds, prices); // the whole change
        double subtotal = calculateSubtotal(prices);
        double discount = calculateDiscount(subtotal, couponCode);
        double total = calculateTotal(subtotal, discount);
        notifyCustomer(customer.id(), itemIds.size(), total);
        saveOrder(customer.id(), total);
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
        OrderServiceVip service = new OrderServiceVip();
        List<String> itemIds = List.of("book", "pen");
        List<Double> prices = List.of(300.0); // two items but one price, so standard validation rejects it

        try {
            service.processOrder(new Customer("C-101", false), itemIds, prices, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Standard customer rejected: " + e.getMessage());
        }
        service.processOrder(new Customer("V-007", true), itemIds, prices, null);
    }
}
