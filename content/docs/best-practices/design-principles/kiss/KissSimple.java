// KISS: the same report as one clear method.
public class KissSimple {
    public static void main(String[] args) {
        System.out.println(dailyReport(60));
    }

    static String dailyReport(int total) {
        return "Daily report\nTotal: " + total;
    }
}
