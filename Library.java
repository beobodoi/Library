import java.util.ArrayList;
import java.util.List;

public class Library {
    private final String LIBRARY_NAME;
    private List<LibraryItem> items = new ArrayList<>();

    public Library(String name) {
        this.LIBRARY_NAME = name;
    }

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void removeItem(String id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    
    public LibraryItem searchItem(String title) {
        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null;
    }

    public List<LibraryItem> searchItem(String title, String author) {
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item instanceof Book book) {
                if (book.getTitle().equalsIgnoreCase(title)
                        && book.getAuthor().equalsIgnoreCase(author)) {
                    result.add(book);
                }
            }
        }
        return result;
    }

    public LibraryItem searchItem(int id) {
        return searchItem(String.valueOf(id));
    }

    public String getLIBRARY_NAME() {
        return LIBRARY_NAME;
    }

    public List<LibraryItem> getItems() {
        return items;
    }

    public void setItems(List<LibraryItem> items) {
        this.items = items;
    }
}
