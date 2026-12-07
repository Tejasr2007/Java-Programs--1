
public class Book {

    private int id;
    private String name;
    private String author;
    private boolean issued;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = false;
    }

    public void issueBook() {
        if (issued == false) {
            issued = true;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book Already Issued");
        }
    }

    public void returnBook() {
        if (issued == true) {
            issued = false;
            System.out.println("Book Returned Successfully");
        } else {
            System.out.println("Book Was Not Issued");
        }
    }

    public void displayBook() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + issued);
    }
}
