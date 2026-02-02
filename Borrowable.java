
public interface Borrowable {

    void checkOut(Member member);

    void returnItem();

    default boolean isOverdue(int daysBorrowed) {
        return daysBorrowed > 14;
    }
}
