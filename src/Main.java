public class Main {
    public static void main(String[] args) {
        BookService service = new BookService();
        service.add(new Book("Көшпенділер"));
        service.add(new Book("Абай жолы"));
        service.add(new Book(""));
        System.out.println("Іздеу: " + service.search("абай").get(0).getTitle());
        for (Book b : service.sortByTitle()) System.out.println(b.getTitle());
    }
}