import java.util.Scanner;
abstract class Book {
    protected String bookName;
    protected String author;
    private double price;
    private boolean isIssued;
    public Book(String bookName, String author, double price) {
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.isIssued = false;
    }
    public abstract boolean canBeIssued();
    public void issueBook() {
        if (!isIssued && canBeIssued()) {
            isIssued = true;
            System.out.println("Book issued: " + bookName);
        } else {
            System.out.println("Book cannot be issued.");
        }
    }
    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println("Book returned: " + bookName);
        } else {
            System.out.println("Book was not issued.");
        }
    }
    protected double getPrice() {
        return price;
    }
    public void display() {
        System.out.println("Book: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Issued: " + isIssued);
    }
}
class ReferenceBook extends Book {
    public ReferenceBook(String bookName, String author, double price) {
        super(bookName, author, price);
    }
    @Override
    public boolean canBeIssued() {
        return false;
    }
    @Override
    public void issueBook() {
        System.out.println("Reference books cannot be issued. In-library use only.");
    }
}
public class Q4_LibraryBook {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book name: ");
        String bname = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        Book b = new ReferenceBook(bname, author, price) {
            @Override
            public boolean canBeIssued() { return true; }
        };
        System.out.println("\n--- Book Details ---");
        b.display();
        b.issueBook();
        b.returnBook();
        System.out.print("\nEnter reference book name: ");
        String rname = sc.nextLine();
        System.out.print("Enter author: ");
        String rauthor = sc.nextLine();
        System.out.print("Enter price: ");
        double rprice = sc.nextDouble();
        ReferenceBook rb = new ReferenceBook(rname, rauthor, rprice);
        System.out.println("\n--- Reference Book Details ---");
        rb.display();
        rb.issueBook();
        sc.close();
    }
}
