import java.util.*;

public class InMemoryBookRepository implements BookRepository {
    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private int nextId = 1;

    public void save(Book book) { books.put(nextId++, book); }
    public Book findById(int id) { return books.get(id); }
    public void deleteById(int id) { books.remove(id); }
    public Map<Integer, Book> findAll() { return books; }
}