import java.util.ArrayList;
import java.util.List;

public class Library {
    private static List<Book> booksCatalog=new ArrayList<>();
    private static List<Book> availableBooks=new ArrayList<>();
    private static List<Book> rentedBooks=new ArrayList<>();

    public static List<Book> getBooksCatalog() {
        return booksCatalog;
    }

    public static List<Book> getAvailableBooks() {
        return availableBooks;
    }

    public static List<Book> getRentedBooks() {
        return rentedBooks;
    }

    public static void addBooks(List<Book> books){
        booksCatalog.addAll(books);
        availableBooks.addAll(books);
    }

    public static void addBook(Book newBook){
        booksCatalog.add(newBook);
        availableBooks.add(newBook);
    }




}
