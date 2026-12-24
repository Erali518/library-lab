import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Form {
    static final InMemoryBookRepository repo = new InMemoryBookRepository();
    static final DefaultListModel<String> model = new DefaultListModel<>();

    public static void main(String[] args) {
        JTextField title = new JTextField();
        JTextField query = new JTextField();
        JTextField idField = new JTextField();

        JButton add = new JButton("Кітап қосу");
        JButton find = new JButton("Іздеу");
        JButton byId = new JButton("ID бойынша табу");
        JButton delete = new JButton("ID бойынша жою");
        JButton sort = new JButton("Сұрыптау");
        JButton all = new JButton("Барлық кітап");

        add.addActionListener(e -> {
            if (title.getText().isBlank()) {
                message("Кітап атауын жазыңыз");
                return;
            }
            repo.save(new Book(title.getText()));
            title.setText("");
            show(List.copyOf(repo.findAll().values()));
        });
        find.addActionListener(e -> show(service().search(query.getText())));
        sort.addActionListener(e -> show(service().sortByTitle()));
        all.addActionListener(e -> show(List.copyOf(repo.findAll().values())));
        byId.addActionListener(e -> {
            Book book = repo.findById(readId(idField));
            message(book == null ? "Кітап табылмады" : book.getTitle());
        });
        delete.addActionListener(e -> {
            int id = readId(idField);
            if (repo.findById(id) == null) {
                message("Кітап табылмады");
                return;
            }
            repo.deleteById(id);
            show(List.copyOf(repo.findAll().values()));
        });

        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));
        for (JComponent c : new JComponent[]{title, add, query, find, idField, byId, sort, delete}) top.add(c);

        JFrame frame = new JFrame("Кітапхана жүйесі");
        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(new JList<>(model)));
        frame.add(all, BorderLayout.SOUTH);
        frame.setSize(500, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static BookService service() {
        BookService service = new BookService();
        repo.findAll().values().forEach(service::add);
        return service;
    }

    static void show(List<Book> books) {
        model.clear();
        for (Book book : books)
            for (var entry : repo.findAll().entrySet())
                if (entry.getValue() == book) model.addElement(entry.getKey() + ". " + book.getTitle());
    }

    static int readId(JTextField field) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void message(String text) { JOptionPane.showMessageDialog(null, text); }
}