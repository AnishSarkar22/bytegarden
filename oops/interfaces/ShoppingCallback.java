package oops.interfaces;

interface Member {
    void callback();
}

class Store {
    private Member[] members = new Member[10];
    private int count = 0;
    
    public void register(Member m) {
        members[count++] = m;
    }
    
    public void inviteSale() {
        for(int i = 0; i < count; i++) {
            members[i].callback();
        }
    }
}

class Customer implements Member {
    private String name;
    
    public Customer(String n) {
        this.name = n;
    }
    
    @Override
    public void callback() {
        System.out.println("Ok, I will visit, " + name);
    }
}

public class ShoppingCallback {
    public static void main(String[] args) {
        Store s = new Store();
        Customer c1 = new Customer("John");
        Customer c2 = new Customer("Smith");
        
        s.register(c1);
        s.register(c2);
        
        s.inviteSale();
    }
}