// Book class created by Riya
class Book {
    

    int bookId;
    String bookName;
    String authorName;
    int authorId;
    boolean available;

    // Constructor
    Book(int id, String name, String author, int aId) {
        bookId = id;
        bookName = name;
        authorName = author;
        authorId = aId;
        available = true;
    }

    // Display book information
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author Name: " + authorName);
        System.out.println("Author ID: " + authorId);

        if (available == true) {
            System.out.println("Status: Available");
        } else {
            System.out.println("Status: Borrowed");
        }

        System.out.println("----------------------");
    }
}
// Created by nazifa
public class Main {

    static Book books[] = new Book[100];
    static int totalBooks = 0;

    // Add book
    static void addBook(int id, String name, String author, int aId) {

        if (totalBooks < books.length) {
            books[totalBooks] = new Book(id, name, author, aId);
            totalBooks++;

            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }
        // Show all books
    static void showBooks() {
        if (totalBooks == 0) {
            System.out.println("No books available.");
        } else {
            System.out.println("\n===== ALL BOOKS =====");
            for (int i = 0; i < totalBooks; i++) {
                books[i].displayBook();
            }
        }
    }
    
    //Main function created by Riya
        
    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("================================");

        addBook(101, "Java Programming", "Nazifa", 252115058);
        addBook(102, "Data Structures", "Riya", 252115098);

        showBooks();
    }
}
