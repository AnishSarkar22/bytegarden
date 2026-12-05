// An enum with a field, a constructor and methods: each constant carries its own data
public class EnumWithData {
    public static void main(String[] args) {
        Size order = Size.LARGE;
        System.out.println(order + ": " + order.getMl() + " ml, Rs " + order.price());  // LARGE: 500 ml, Rs 200

        // Every size, using its own data: no switch needed
        for (Size s : Size.values()) {
            System.out.println(s.label());               // Small (250 ml) / Medium (350 ml) / Large (500 ml)
        }

        // An enum can implement an interface, like any class
        Discount d = Size.SMALL;
        System.out.println(d.percent() + "% off");       // 0% off
        System.out.println(Size.LARGE.percent() + "% off");  // 10% off
    }
}

interface Discount {
    int percent();
}

enum Size implements Discount {
    SMALL(250), MEDIUM(350), LARGE(500);   // each constant calls the constructor; ends with ;

    private final int ml;                  // every constant gets its own copy

    Size(int ml) {                         // always private: no one else can create a Size
        this.ml = ml;
    }

    int getMl() {
        return ml;
    }

    int price() {
        return ml * 2 / 5;                 // Rs 2 for every 5 ml
    }

    String label() {
        String name = name().charAt(0) + name().substring(1).toLowerCase();
        return name + " (" + ml + " ml)";
    }

    public int percent() {
        return this == LARGE ? 10 : 0;
    }
}
