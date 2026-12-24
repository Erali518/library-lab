public interface BookRepository {
    void save(Book book);

    // іздеу
    Book findById(int id);

    // басқа әдістер

    // жою
    void deleteById(int id);
}