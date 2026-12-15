// Template Method: the base class fixes the sequence, subclasses fill in the steps.
public class TemplateMethod {
    public static void main(String[] args) {
        System.out.println(new SalesReport().generate());
        System.out.println();
        System.out.println(new StockReport().generate());
    }
}

abstract class ReportGenerator {
    // the template: final, so no subclass can change the order of the steps
    final String generate() {
        return header() + "\n" + body() + "\n" + footer();
    }

    String header() {          // optional step with a default
        return "== Report ==";
    }

    abstract String body();    // required step: each subclass supplies it

    String footer() {
        return "== end ==";
    }
}

class SalesReport extends ReportGenerator {
    String body() {
        return "Sales: 120 units";
    }
}

class StockReport extends ReportGenerator {
    @Override
    String header() {
        return "== Stock Report ==";
    }

    String body() {
        return "Stock: 40 units";
    }
}
