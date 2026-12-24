import javax.swing.*;
import java.awt.*;

public class Form {
    public static void main(String[] args) {
        BookService service = new BookService();
        DefaultListModel<String> model = new DefaultListModel<>();
        JTextField title = new JTextField(20);
        JTextField query = new JTextField(20);
        JButton add = new JButton("Кітап қосу");
        JButton find = new JButton("Іздеу");

        Runnable show = () -> {
            model.clear();
            for (Book b : service.search(query.getText())) model.addElement(b.getTitle());
        };
        add.addActionListener(e -> {
            if (title.getText().isBlank()) {
                JOptionPane.showMessageDialog(null, "Кітап атауын жазыңыз");
                return;
            }
            service.add(new Book(title.getText()));
            title.setText("");
            query.setText("");
            show.run();
        });
        find.addActionListener(e -> show.run());

        JPanel top = new JPanel(new GridLayout(2, 2));
        top.add(title);
        top.add(add);
        top.add(query);
        top.add(find);

        JFrame frame = new JFrame("Кітапхана жүйесі");
        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(new JList<>(model)));
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}