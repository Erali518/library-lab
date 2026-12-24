public class Book {
    private String title;

    public Book(String title) {
        this.title = title;
    }

    // getters
    public String getTitle() {
        return title == null || title.isBlank() ? "Атаусыз" : title.trim().toUpperCase();
    }
}