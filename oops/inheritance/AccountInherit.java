package oops.inheritance;

class Account {
    private String accNo;
    private String name;
    private String address;
    private String phno;
    private String dob;
    protected long balance;

    public Account(String acc, String n, String add, String phno, String dob) {
        this.accNo = acc;
        this.name = n;
        this.address = add;
        this.phno = phno;
        this.dob = dob;
        this.balance = 0;
    }

    public String getAccNo() {
        return this.accNo;
    }

    public String getName() {
        return this.name;
    }

    public String getAddress() {
        return this.address;
    }

    public String getPhno() {
        return this.phno;
    }

    public String getDOB() {
        return this.dob;
    }

    public long getBalance() {
        return this.balance;
    }

    public void setAddress(String add) {
        this.address = add;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }
}

class SavingsAccount extends Account {
    public SavingsAccount(String acc, String n, String add, String phno, String dob) {
        super(acc, n, add, phno, dob);
    }

    public void deposit(long amt) {
        this.balance += amt;
    }

    public void withdraw(long amt) {
        if (amt <= this.balance) {
            this.balance -= amt;
        }
    }
}

class LoanAccount extends Account {
    public LoanAccount(String acc, String n, String add, String phno, String dob) {
        super(acc, n, add, phno, dob);
    }

    public void payEMI(long amt) {
        this.balance -= amt;
    }

    public void repay(long amt) {
        if (this.balance == amt) {
            this.balance = 0;
        }
    }
}

public class AccountInherit {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SB001", "John", "123 Street", "1234567890", "01/01/1990");
        sa.deposit(1000);
        System.out.println("Balance: " + sa.getBalance());

        LoanAccount la = new LoanAccount("LN001", "Smith", "456 Avenue", "0987654321", "02/02/1995");
        la.payEMI(500);
        System.out.println("Loan Balance: " + la.getBalance());
    }
}