
import java.util.Objects;

public class Book extends LibraryItem implements Borrowable {

    private String author;
    private String isbn;
    private Member borrowedBy;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Book(String id, String title, boolean isAvailable, String author, String isbn) {
        super(id, title, isAvailable);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.50;
    }

    @Override
    public String toString() {
        return "Id:" + getId() + "-Title:" + getTitle() + "-Author:" + author + "-ISBN:" + isbn;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book)) {
            return false;
        }
        Book Book = (Book) obj;
        return Objects.equals(isbn, Book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public void checkOut(Member member) {
        if (isIsAvailable()) {
            borrowedBy = member;
            setIsAvailable(true);
            System.out.println("Sách đã đc lấy bởi:" + member);
        } else {
            System.out.println("sách không khả dụng");
        }
    }

    @Override
    public void returnItem() {
        borrowedBy = null;
        setIsAvailable(true);
        System.out.println("Sách đã đc trả lại");
    }

    public Member getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(Member borrowedBy) {
        this.borrowedBy = borrowedBy;
    }
}
