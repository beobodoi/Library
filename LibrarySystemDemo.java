
import java.util.HashSet;
import java.util.Set;

public class LibrarySystemDemo {

    public static void main(String[] args) {

        // Create objects using parent class reference
        LibraryItem item1 = new Book("1", "Java Basics", true, "John Doe", "123-456");
        LibraryItem item2 = new Magazine("2", "Tech Monthly", true, 42);

// Call calculateLateFee() - different implementations execute
        System.out.println("Book late fee: " + item1.calculateLateFee(10));
        System.out.println("Magazine late fee: " + item2.calculateLateFee(10));

        // Access static field without creating an instance
        System.out.println("Total members: " + Member.totalMembers);
        // Access static field without creating an instance
        System.out.println("Total members: " + Member.totalMembers);// Create a HashSet to test the contract
        Set<Book> bookSet = new HashSet<>();

        Book book1 = new Book("1", "Java Guide", true, "Jane Smith", "111-222");
        Book book2 = new Book("2", "Java Guide", true, "Jane Smith", "111-222");

        bookSet.add(book1);
        bookSet.add(book2);

// Should only contain one book if equals() and hashCode() are properly implemented
        System.out.println("Set size: " + bookSet.size()); // Should be 1Library library = new Library("City Library");

        Library library = new Library("City Library");

// Call different versions of searchItem()
        library.searchItem("Java");
        library.searchItem("Java", "John Doe");
        library.searchItem(1);
    }
}
