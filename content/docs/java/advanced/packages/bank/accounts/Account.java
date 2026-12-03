// One field of each access level, in the bank.accounts package
package bank.accounts;

public class Account {
    public String owner;        // public: everywhere
    protected double balance;   // protected: same package, and subclasses in any package
    int branchCode;             // no modifier: same package only
    private String pin;         // private: this class only

    public Account(String owner, double balance, int branchCode, String pin) {
        this.owner = owner;
        this.balance = balance;
        this.branchCode = branchCode;
        this.pin = pin;
    }

    public boolean checkPin(String attempt) {
        return pin.equals(attempt);   // private is fine inside its own class
    }
}
