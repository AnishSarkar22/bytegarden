// A small library system: each class sets up its objects in a constructor, and the rest of the code relies on that

class Book {
    String title;
    String author;
    boolean borrowed;

    // Constructor: every book must have a title and an author
    Book(String title, String author) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("A book needs a title");
        }
        this.title = title;
        this.author = author;
        this.borrowed = false;          // every new book starts on the shelf
    }
}

class Member {
    String name;
    int maxBooks;
    int borrowedCount;

    // Constructor 1: a member with a custom limit
    Member(String name, int maxBooks) {
        this.name = name;
        this.maxBooks = maxBooks;
        this.borrowedCount = 0;
    }

    // Constructor 2: a normal member, limit of 2 books
    Member(String name) {
        this(name, 2);                  // reuse constructor 1
    }
}

class Library {
    Book[] books;
    int count;

    // Constructor: a library with room for a given number of books
    Library(int capacity) {
        books = new Book[capacity];
        count = 0;
    }

    void addBook(String title, String author) {
        books[count] = new Book(title, author);   // the Book constructor runs here
        count++;
    }

    void borrow(Member m, String title) {
        for (int i = 0; i < count; i++) {
            Book b = books[i];
            if (b.title.equals(title)) {
                if (b.borrowed) {
                    System.out.println(m.name + ": \"" + title + "\" is already borrowed");
                } else if (m.borrowedCount == m.maxBooks) {
                    System.out.println(m.name + ": limit of " + m.maxBooks + " books reached");
                } else {
                    b.borrowed = true;
                    m.borrowedCount++;
                    System.out.println(m.name + " borrowed \"" + title + "\"");
                }
                return;
            }
        }
        System.out.println(m.name + ": no book called \"" + title + "\"");
    }

    void showShelf() {
        System.out.println("--- Shelf ---");
        for (int i = 0; i < count; i++) {
            String status = books[i].borrowed ? "borrowed" : "available";
            System.out.println(books[i].title + " by " + books[i].author + " (" + status + ")");
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library(10);              // Library constructor

        lib.addBook("Clean Code", "Robert Martin");
        lib.addBook("Effective Java", "Joshua Bloch");
        lib.addBook("Head First Java", "Kathy Sierra");

        Member anish = new Member("Anish");         // Member(String): limit 2
        Member teacher = new Member("Ms. Rao", 5);  // Member(String, int): limit 5

        lib.borrow(anish, "Clean Code");
        lib.borrow(anish, "Effective Java");
        lib.borrow(anish, "Head First Java");       // over the limit
        lib.borrow(teacher, "Clean Code");          // already taken
        lib.borrow(teacher, "Head First Java");

        lib.showShelf();

        try {
            lib.addBook("", "Nobody");              // the Book constructor rejects this
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
