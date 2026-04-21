import java.sql.Connection;
import java.sql.DriverManager;

public class DbPing {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/studata", "root", "1234")) {
            System.out.println("DB connection OK: " + (c != null && !c.isClosed()));
        }
    }
}
