// Shows a bug caused by a name that says one thing while the variable holds another.
public class MisleadingName {
    static double priceAfterDiscountBuggy(double price) {
        double discount = price * 0.90;  // the name says "discount", but this is the discounted price
        return price - discount;         // the reader trusts the name and subtracts it again
    }

    static double priceAfterDiscount(double price) {
        double discountedPrice = price * 0.90;
        return discountedPrice;
    }

    public static void main(String[] args) {
        System.out.println(priceAfterDiscountBuggy(100.0)); // 10.0
        System.out.println(priceAfterDiscount(100.0));      // 90.0
    }
}
