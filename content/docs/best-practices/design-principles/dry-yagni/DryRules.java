// DRY done right: share the one rule that is truly the same, keep the policies separate.
public class DryRules {
    public static void main(String[] args) {
        System.out.println(Signup.accepts("ann+news@gmail.com")); // true
        System.out.println(Payroll.accepts("ann@gmail.com"));     // false
        System.out.println(Payroll.accepts("ann@corp.com"));      // true
        System.out.println(Newsletter.accepts("not an email"));   // false
    }
}

class EmailSyntax { // one authoritative definition of "looks like an e-mail"
    static boolean looksValid(String email) {
        return email.contains("@") && !email.contains(" ");
    }
}

class CorporateDomainPolicy { // one authoritative home for the corporate rule
    static boolean isCorporate(String email) {
        return email.endsWith("@corp.com");
    }
}

class Signup { // allows + tags and any domain
    static boolean accepts(String email) {
        return EmailSyntax.looksValid(email);
    }
}

class Payroll { // corporate addresses only
    static boolean accepts(String email) {
        return EmailSyntax.looksValid(email) && CorporateDomainPolicy.isCorporate(email);
    }
}

class Newsletter { // plain syntax check
    static boolean accepts(String email) {
        return EmailSyntax.looksValid(email);
    }
}
