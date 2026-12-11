// Shows which comments earn their place and which should be replaced by a better name or deleted.
import java.util.ArrayList;
import java.util.List;

public class CommentKinds {
    // Bad: noise, it repeats the code
    private int count; // the count

    // Bad: journal entry, version control already records this
    // 2023-04-02 Ravi: added retry
    // 2023-06-11 Asha: removed retry

    /** Bad: redundant Javadoc */
    int getCount() {
        return count;
    }

    // Replace with a name: the method name below says "check if employee is eligible for full benefits"
    static boolean isEligibleForFullBenefits(int yearsOfService, boolean fullTime) {
        return fullTime && yearsOfService >= 2;
    }

    // Bad: commented-out code, delete it
    // int old = computeLegacyBonus();

    // Good: intent, explains a decision the code cannot show
    // Sorted as plain text: ISO dates sort correctly that way, and the downstream report expects it
    static List<String> oldestFirst(List<String> isoDates) {
        List<String> copy = new ArrayList<>(isoDates);
        copy.sort(null);
        return copy;
    }

    // Good: warning about a consequence
    // WARNING: takes about a minute on a full production dataset, do not call from a request thread
    static void rebuildReportCache() {
        System.out.println("cache rebuilt");
    }

    // Good: TODO with a ticket, so it can be found and closed
    // TODO(HR-482): remove after the legacy payroll export is switched off

    public static void main(String[] args) {
        System.out.println(isEligibleForFullBenefits(3, true));
        System.out.println(oldestFirst(List.of("2026-03-02", "2026-01-15")));
        rebuildReportCache();
    }
}
