// program to demonstrate the relationship between two classes using constructors
package oops.constructors;

class Product {
    private String itemNo;
    private String name;
    private double price;
    private short qty;

    public Product(String itemNo) {
        this.itemNo = itemNo;
    }

    public Product(String itemNo, String name) {
        this.itemNo = itemNo;
        this.name = name;
    }

    public Product(String itemNo, String name, double price, short qty) {
        this.itemNo = itemNo;
        this.name = name;
        setPrice(price);
        setQuantity(qty);
    }

    public String getItemNo() {
        return itemNo;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public short getQuantity() {
        return qty;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(short qty) {
        this.qty = qty;
    }
}

class Customer {
    private String custId;
    private String name;
    private String address;
    private String phno;

    public Customer(String custId, String name) {
        this.custId = custId;
        this.name = name;
    }

    public Customer(String custId, String name, String address, String phno) {
        this.custId = custId;
        this.name = name;
        setAddress(address);
        setPhno(phno);
    }

    public String getCustId() {
        return custId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhno() {
        return phno;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }
}

public class RelationshipTest {
    public static void main(String[] args) {
        // Example usage
        Product product = new Product("P001", "Laptop", 999.99, (short) 10);
        Customer customer = new Customer("C001", "John Doe", "123 Main St", "555-1234");

        System.out.println("Product: " + product.getName() + ", Price: " + product.getPrice());
        System.out.println("Customer: " + customer.getName() + ", Phone: " + customer.getPhno());
    }
}