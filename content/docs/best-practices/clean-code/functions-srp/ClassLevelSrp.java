// Shows SRP at class level: one class with three reasons to change, then the same work split by reason.
import java.util.List;

class InvoiceDoingEverything {
    private final List<Double> lineAmounts;

    InvoiceDoingEverything(List<Double> lineAmounts) {
        this.lineAmounts = lineAmounts;
    }

    double total() {                       // changes when pricing rules change
        return lineAmounts.stream().mapToDouble(Double::doubleValue).sum() * 1.18;
    }

    String print() {                       // changes when the layout changes
        return "Invoice total: " + total();
    }

    void save() {                          // changes when the storage changes
        System.out.println("INSERT INTO invoice VALUES (" + total() + ")");
    }
}

class Invoice {
    private final List<Double> lineAmounts;

    Invoice(List<Double> lineAmounts) {
        this.lineAmounts = lineAmounts;
    }

    double total() {
        return lineAmounts.stream().mapToDouble(Double::doubleValue).sum() * 1.18;
    }
}

class InvoicePrinter {
    String print(Invoice invoice) {
        return "Invoice total: " + invoice.total();
    }
}

class InvoiceRepository {
    void save(Invoice invoice) {
        System.out.println("INSERT INTO invoice VALUES (" + invoice.total() + ")");
    }
}

public class ClassLevelSrp {
    public static void main(String[] args) {
        InvoiceDoingEverything bad = new InvoiceDoingEverything(List.of(100.0, 50.0));
        System.out.println(bad.print());
        bad.save();

        Invoice invoice = new Invoice(List.of(100.0, 50.0));
        System.out.println(new InvoicePrinter().print(invoice));
        new InvoiceRepository().save(invoice);
    }
}
