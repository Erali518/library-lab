import java.util.*;

public class BookService {
    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(book);
    }

    public List<Book> search(String text) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(text.toLowerCase())) result.add(b);
        }
        return result;
    }

    // сұрыптау
    public List<Book> sortByTitle() {
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort(Comparator.comparing(Book::getTitle));
        return sorted;
    }
}