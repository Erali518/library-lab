public class RepoTest {
    public static void main(String[] args) {
        BookRepository repo = new InMemoryBookRepository();
        repo.save(new Book("Абай жолы"));
        repo.save(new Book("Көшпенділер"));
        check("findById(1)", repo.findById(1).getTitle().equals("АБАЙ ЖОЛЫ"));
        check("findById(99)", repo.findById(99) == null);
        repo.deleteById(1);
        check("deleteById(1)", repo.findById(1) == null);
        check("2-кітап сақталды", repo.findById(2) != null);
    }
    static void check(String name, boolean ok) {
        System.out.println(name + ": " + (ok ? "ӨТТІ" : "ҚАТЕ"));
    }
}