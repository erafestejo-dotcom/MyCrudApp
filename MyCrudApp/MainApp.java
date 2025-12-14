import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class MainApp extends JFrame {

    JTextField txtName, txtEmail, txtId;
    JTextArea area;

    public MainApp() {
        UserDAO.createTable();

        setTitle("Simple CRUD App");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        txtId = new JTextField(5);
        txtName = new JTextField(15);
        txtEmail = new JTextField(15);
        area = new JTextArea(10, 30);

        JButton add = new JButton("Add");
        JButton view = new JButton("View");
        JButton delete = new JButton("Delete");

        add(new JLabel("ID"));
        add(txtId);
        add(new JLabel("Name"));
        add(txtName);
        add(new JLabel("Email"));
        add(txtEmail);

        add(add);
        add(view);
        add(delete);
        add(new JScrollPane(area));

        add.addActionListener(e -> {
            UserDAO.addUser(txtName.getText(), txtEmail.getText());
            area.setText("User Added\n");
        });

        view.addActionListener(e -> {
            try {
                area.setText("");
                ResultSet rs = UserDAO.getUsers();
                while (rs.next()) {
                    area.append(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + "\n"
                    );
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        });

        delete.addActionListener(e -> {
            UserDAO.deleteUser(Integer.parseInt(txtId.getText()));
            area.setText("User Deleted\n");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainApp();
    }
}
