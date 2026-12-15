// DIP applied: ReportService depends on a contract it owns, and the implementation is injected.
import java.util.Map;

public class DipAfter {
    public static void main(String[] args) {
        // production wiring
        ReportService production = new ReportService(new MySqlReportRepository());
        System.out.println(production.generate("R-1"));

        // test wiring: same ReportService, no database
        ReportService test = new ReportService(new InMemoryReportRepository(Map.of("R-1", "Fake report")));
        System.out.println(test.generate("R-1"));
    }
}

interface ReportRepository {
    String find(String id);
}

class MySqlReportRepository implements ReportRepository {
    public String find(String id) {
        System.out.println("Connecting to MySQL...");
        return "Report " + id;
    }
}

class InMemoryReportRepository implements ReportRepository {
    private final Map<String, String> reports;

    InMemoryReportRepository(Map<String, String> reports) {
        this.reports = reports;
    }

    public String find(String id) {
        return reports.get(id);
    }
}

class ReportService {
    private final ReportRepository repository;

    ReportService(ReportRepository repository) { // injected from outside
        this.repository = repository;
    }

    String generate(String id) {
        return repository.find(id);
    }
}
