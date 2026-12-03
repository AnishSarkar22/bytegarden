// Another package, not a subclass: only public members are visible
package bank;

import bank.accounts.Account;
import bank.accounts.Teller;
import bank.loans.LoanAccount;

public class Main {
    public static void main(String[] args) {
        Account a = new Account("Riya", 5000.0, 101, "1234");

        System.out.println("Main sees owner: " + a.owner);         // public
        // System.out.println(a.balance);    // error: balance has protected access in Account
        // System.out.println(a.branchCode); // error: branchCode is not public in Account; cannot be accessed from outside package
        System.out.println("PIN correct? " + a.checkPin("1234"));  // private pin, used through a public method

        Teller.inspect(a);

        LoanAccount loan = new LoanAccount("Rahul", 20000.0);
        loan.summary();
    }
}
