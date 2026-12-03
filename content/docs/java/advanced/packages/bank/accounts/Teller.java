// Same package as Account: everything except private is visible
package bank.accounts;

public class Teller {
    public static void inspect(Account a) {
        System.out.println("Teller sees owner: " + a.owner);       // public
        System.out.println("Teller sees balance: " + a.balance);   // protected: same package
        System.out.println("Teller sees branch: " + a.branchCode); // no modifier: same package
        // System.out.println(a.pin); // error: pin has private access in Account
    }
}
