package packageManagement.packages.bookdetails;

public class Book {
    private String bookName;
    private String authorName;
    private double price;
    private int yearofPublishing;

    public Book(String bookName, String authorName, double price, int yearofPublishing) {
        this.bookName = bookName;
        this.authorName = authorName;
        this.price = price;
        this.yearofPublishing = yearofPublishing;
    }

    public String getBookName() {
        return bookName;
    }
    public String getauthorName() {
        return authorName;
    }
    public double getPrice() {
        return price;
    }
    public int getYearofPublishing() {
        return yearofPublishing;
    }

    public void displayDetails() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Author Name: " + authorName);
        System.out.println("Price: " + price);
        System.out.println("Year of Publishing: " + yearofPublishing);
    }
}
