public class Book {
    private String name;
    private User ownedBy;

    public Book(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getOwnedBy() {
        return ownedBy;
    }

    public void setOwnedBy(User ownedBy) {
        this.ownedBy = ownedBy;
    }

    @Override
    public String toString() {
        return "Book{" +
                "name='" + name  ;

    }
}
