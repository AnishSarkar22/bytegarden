// Over-eager DRY: three different policies squeezed into one helper with flags.
public class DryFlags {
    public static void main(String[] args) {
        System.out.println(EmailUtil.isValid("ann+news@corp.com", true, false)); // true
        System.out.println(EmailUtil.isValid("ann@gmail.com", false, true));     // false
        // what does (true, true) mean? every new requirement adds another flag
    }
}

class EmailUtil {
    static boolean isValid(String email, boolean allowTag, boolean requireCorporate) {
        if (!email.contains("@") || email.contains(" ")) {
            return false;
        }
        if (!allowTag && email.contains("+")) {
            return false;
        }
        return !requireCorporate || email.endsWith("@corp.com");
    }
}
