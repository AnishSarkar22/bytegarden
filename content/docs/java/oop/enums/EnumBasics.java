// A simple enum: a fixed list of values, used in an if, a switch, a loop, and with its built-in methods
public class EnumBasics {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED;
        System.out.println(status);                      // SHIPPED

        // if: check one value with ==
        if (status == OrderStatus.SHIPPED) {
            System.out.println("Track your parcel");     // Track your parcel
        }

        // switch: the case labels use the bare constant names
        switch (status) {
            case PLACED:
                System.out.println("Packing your order");
                break;
            case SHIPPED:
                System.out.println("On the way");        // On the way
                break;
            case DELIVERED:
                System.out.println("Enjoy!");
                break;
            case CANCELLED:
                System.out.println("Refund started");
                break;
        }

        // switch expression: gives back a value, and must cover every constant
        String eta = switch (status) {
            case PLACED -> "3 days";
            case SHIPPED -> "1 day";
            case DELIVERED, CANCELLED -> "-";
        };
        System.out.println("Arrives in: " + eta);        // Arrives in: 1 day

        // values(): every constant, in the order they are written
        for (OrderStatus s : OrderStatus.values()) {
            System.out.println(s.ordinal() + " " + s.name());  // 0 PLACED ... 3 CANCELLED
        }

        // valueOf(): text to constant, exact spelling only
        OrderStatus fromText = OrderStatus.valueOf("DELIVERED");
        System.out.println(fromText);                    // DELIVERED

        // == is safe: each constant is exactly one object
        System.out.println(fromText == OrderStatus.DELIVERED);  // true

        // A wrong name throws an exception (it's case-sensitive too)
        try {
            OrderStatus.valueOf("delivered");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());          // No enum constant OrderStatus.delivered
        }
    }
}

enum OrderStatus {
    PLACED, SHIPPED, DELIVERED, CANCELLED
}
