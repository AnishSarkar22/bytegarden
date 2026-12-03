// A subclass in another package: public and protected are visible, the rest isn't
package bank.loans;

import bank.accounts.Account;

public class LoanAccount extends Account {
    public LoanAccount(String owner, double balance) {
        super(owner, balance, 101, "0000");
    }

    public void summary() {
        System.out.println("Loan owner: " + owner);       // public
        System.out.println("Loan balance: " + balance);   // protected: inherited by a subclass
        // System.out.println(branchCode); // error: branchCode is not public in Account; cannot be accessed from outside package
        // System.out.println(pin);        // error: pin has private access in Account
    }
}
