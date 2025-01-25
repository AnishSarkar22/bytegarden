// import bookdetails.Book; - This is used when the Main.java is in different folder and we need to import this class

// Run by typing "javac packageManagement/packages/bookdetails/Main.java" and then "java packageManagement.packages.bookdetails.Main"

package packageManagement.packages.bookdetails;

public class Main {
    public static void main(String[] args) {
        Book book2 = new Book("java", "F. Scott", 10.0, 2020);
        Book book1 = new Book("python", "Brian Jones", 1000.0, 2023);
        
        System.out.println("Details of book 1");
        book1.displayDetails();
        System.out.print("\n");
        System.out.println("Details of book 2");
        book2.displayDetails();
    }
}
