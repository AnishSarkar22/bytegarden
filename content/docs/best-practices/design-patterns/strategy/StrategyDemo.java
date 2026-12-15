// Strategy: formats live in their own classes, and a lambda is a strategy when it fits in one method.
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StrategyDemo {
    public static void main(String[] args) {
        List<String> rows = List.of("Ann,30", "Bob,25");

        ReportExporter exporter = new ReportExporter(new PdfExport());
        exporter.export(rows);

        exporter.setStrategy(new CsvExport()); // swapped at run time
        exporter.export(rows);

        exporter.setStrategy(new ExcelExport()); // a new format is a new class: the exporter is untouched
        exporter.export(rows);

        // ExportStrategy has one abstract method, so a lambda is a strategy
        exporter.setStrategy(data -> System.out.println("JSON: " + data));
        exporter.export(rows);

        // Comparator is the JDK's Strategy: List.sort is the Context
        List<String> names = new ArrayList<>(List.of("Cara", "Al", "Bob"));
        names.sort(Comparator.comparing(String::length)); // lambda-style strategy
        System.out.println(names); // [Al, Bob, Cara]
        names.sort(new Comparator<String>() {              // pre-Java 8 style, same strategy
            @Override
            public int compare(String a, String b) {
                return b.compareTo(a);
            }
        });
        System.out.println(names); // [Cara, Bob, Al]
    }
}

interface ExportStrategy {
    void export(List<String> data);
}

class PdfExport implements ExportStrategy {
    public void export(List<String> data) { System.out.println("PDF: " + data); }
}

class CsvExport implements ExportStrategy {
    public void export(List<String> data) { System.out.println("CSV: " + String.join(";", data)); }
}

class ExcelExport implements ExportStrategy {
    public void export(List<String> data) { System.out.println("XLSX: " + data.size() + " rows"); }
}

class ReportExporter { // Context
    private ExportStrategy strategy;

    ReportExporter(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    void setStrategy(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    void export(List<String> data) {
        strategy.export(data); // never knows which format
    }
}
