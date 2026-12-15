// DIP applied: ReportService depends on an interface, and the implementation is passed in.
public class DipAfter {
    public static void main(String[] args) {
        ReportService production = new ReportService(new MySqlReportRepository());
        System.out.println(production.generate("R-1"));

        ReportService test = new ReportService(new FakeReportRepository()); // no database needed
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

class FakeReportRepository implements ReportRepository {
    public String find(String id) {
        return "Fake report";
    }
}

class ReportService {
    private final ReportRepository repository;

    ReportService(ReportRepository repository) { // passed in from outside
        this.repository = repository;
    }

    String generate(String id) {
        return repository.find(id);
    }
}
