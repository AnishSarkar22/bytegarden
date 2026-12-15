// DIP violation: the business class creates its own MySQL repository, so it can't run without MySQL.
public class DipBefore {
    public static void main(String[] args) {
        ReportService service = new ReportService(); // no way to give it another repository
        System.out.println(service.generate("R-1"));
    }
}

class MySqlReportRepository {
    String find(String id) {
        System.out.println("Connecting to MySQL...");
        return "Report " + id;
    }
}

class ReportService {
    private final MySqlReportRepository repository = new MySqlReportRepository(); // hard-wired

    String generate(String id) {
        return repository.find(id);
    }
}
