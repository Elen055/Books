package myPackage;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class MyWindow extends JFrame implements ActionListener {
    private JTextArea textarea = new JTextArea(50,50);
    private JButton button = new JButton("Show Books");
    BooksDAO dao = new BooksDAO();

    public MyWindow() throws Exception {
        setLayout(new FlowLayout());
        add(button);
        add(textarea);

        setTitle("Books");
        setSize(1440, 600);
        setVisible(true);
        button.addActionListener(this);
        button.setBackground(Color.PINK);
        textarea.setBackground(Color.MAGENTA);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

            if (e.getSource() == button) {
                try {
                    textarea.setText("");
                    dao.getAllBooks();
                    String result = dao.print();
                    textarea.setText(result);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    textarea.setText("Error: " + ex.getMessage());

                }
            }
        }
    }


