import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    private static Connection con;

    public static Connection ConnectToDB() {
        if (con != null) {
            return con; // reuse existing connection
        }
        try {
            // Load MariaDB JDBC driver
            Class.forName("org.mariadb.jdbc.Driver");

            // Connect to database
            con = DriverManager.getConnection(
                "jdbc:mariadb://localhost:3306/library", // DB URL
                "root", // DB username
                ""      // DB password (blank for XAMPP)
            );
            System.out.println("Connected Successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("MariaDB JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
}
