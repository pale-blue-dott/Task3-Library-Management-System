import java.util.Date;
import java.util.List;

public class User {
    private String name;
    private String email;
    private Date issuedAt;
    private Library library;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setGmail(String email) {
        this.email = email;
    }

    public Date getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(Date issuedAt) {
        this.issuedAt = issuedAt;
    }

    public void issueBook(String bookName){
        boolean bookAvailable=false;
        List<Book> allAvailableBooks = library.getAvailableBooks();
        Book preferredBook=null;
        for(Book book : allAvailableBooks){
            if(book.getName().equals(bookName)){
                bookAvailable=true;
                preferredBook=book;
                System.out.println("Your book has been issued");
                break;
            }
        }
        if(bookAvailable == false){
            System.out.println("Your book is not available");
            return;
        }
        preferredBook.setOwnedBy(this);
        library.getRentedBooks().add(preferredBook);
        library.getAvailableBooks().remove(preferredBook);
    }

    public void returnBook(Book bookToBeReturned){
        bookToBeReturned.setOwnedBy(null);

        library.getRentedBooks().remove(bookToBeReturned);
        library.getAvailableBooks().add(bookToBeReturned);

    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", gmail='" + email + '\'' +
                ", issuedAt=" + issuedAt +
                '}';
    }
}
