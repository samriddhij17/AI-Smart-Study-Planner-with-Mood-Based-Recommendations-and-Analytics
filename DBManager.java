import java.sql.*;

public class DBManager {

    static Connection con;

    public static void connect() {
        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/planner",
                "root",
                "Samriddhi@123"
            );

            System.out.println("Database Connected!");

        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
        }
    }

    public static void insert(Task t) {
        try {
            String sql = "INSERT INTO tasks VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, t.name);
            ps.setString(2, t.deadline);
            ps.setString(3, t.priority);
            ps.setString(4, t.category);
            ps.setBoolean(5, t.completed);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }
}