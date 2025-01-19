// import bookdetails.Book; // This is used when the Main.java is in different folder and we need to import this class

package packages.bookdetails;

public class Main {
    public static void main(String[] args) {
        Book book2 = new Book("java", "f scott", 10.0, 2020);
        Book book1 = new Book("Anish", "dolu", 1000.0, 2023);
        
        System.out.println("Details of book 1");
        book1.displayDetails();
        System.out.print("\n");
        System.out.println("Details of book 2");
        book2.displayDetails();
    }
}
