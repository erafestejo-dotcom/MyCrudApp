import java.sql.*;

public class UserDAO {

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "name TEXT," +
                     "email TEXT)";

        try (Connection c = DBConnection.connect();
             Statement s = c.createStatement()) {
            s.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void addUser(String name, String email) {
        String sql = "INSERT INTO users(name,email) VALUES(?,?)";

        try (Connection c = DBConnection.connect();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name);
            p.setString(2, email);
            p.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static ResultSet getUsers() {
        String sql = "SELECT * FROM users";
        try {
            Connection c = DBConnection.connect();
            Statement s = c.createStatement();
            return s.executeQuery(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public static void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id=?";

        try (Connection c = DBConnection.connect();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            p.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
