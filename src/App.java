import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args){


        //User user = new User("Ankit", "ankitkumarabhi108@gmail.com");

        List<Book> listOfBooks = new ArrayList<Book>();
        Book mahabharata= new Book("mahabharata");
        Book ramayana= new Book("ramayana");
        Book lotr= new Book("lord of the rings");
        Book got = new Book("game of thrones");
        List<Book> englishNovel = new ArrayList<>();
        englishNovel.add(lotr);
        englishNovel.add(got);
        listOfBooks.add(mahabharata);
        listOfBooks.add(ramayana);
        listOfBooks.addAll(englishNovel);

        Library.addBooks(listOfBooks);

        //user.issueBook("ramayana");
        //System.out.println("All Available Books: "+Library.getAvailableBooks());
        //System.out.println("Complete Book's List: "+Library.getBooksCatalog());
        //System.out.println("Currently Rented Books: "+Library.getRentedBooks());




        System.out.println("Welcome to Maithili Libraries");
        Scanner scanner = new Scanner(System.in);
        User user=null;
        while(true){
            System.out.println("Enter 1 to create your account: ");
            System.out.println("Enter 2 to see all available books: ");
            System.out.println("Enter 3 to issue a book: ");
            System.out.println("Enter 4 to return your book: ");
            System.out.println("Enter 5 for adding book: ");

            int a = scanner.nextInt();
            switch (a){
                case 1 : createUser(scanner, user); break;
                case 2 : System.out.println(Library.getAvailableBooks()); break;
                case 3 : issueABook(scanner, user); break;
                case 4 : returnBook(scanner, user); break;
                case 5: addBook(scanner); break;
            }

        }





    }

    public static boolean userNotValidated(User user){
        if(user==null){
            return true;
        }
        return false;
    }

    public static void addBook(Scanner scanner){

        String name="A";
        while(name.equals("Q")){
            System.out.println("Enter bookName for adding to Library(Enter Q to stop adding: )");
            name=scanner.nextLine();
            Book newBook = new Book(name);
            List<Book>books=Library.getBooksCatalog();
            books.add(newBook);
        }
    }

    public static void returnBook(Scanner scanner, User user){
        if(userNotValidated(user)){
            System.out.println("Create a user to use the application");
            return;
        }
        System.out.println("Enter the book you want to return: ");
        String bookName=scanner.next();
        List<Book> allBooks= Library.getRentedBooks();
        Book bookToBeReturned = null;
        Boolean bookFound=false;
        for(Book book : allBooks){
            if(book.getName().equals(bookName)){
                bookToBeReturned=book;
                bookFound=true;
                break;
            }
        }
        if(bookFound==false){
            System.out.println("Your book is not present");
            return;
        }
        user.returnBook(bookToBeReturned);
    }

    public static void issueABook(Scanner scanner, User user){
        if(userNotValidated(user)){
            System.out.println("Create a user to use the application");
            return;
        }
        System.out.println("Enter book name: ");
        String bookName = scanner.next();

        //user = new User(name, email);
        user.issueBook(bookName);


    }

    public static void createUser(Scanner scanner, User user){
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        scanner.next();
        System.out.println("Enter your email: ");
        String email= scanner.next();
        user=new User(name, email);



    }



}
