import java.sql.Connection;

public class TestDb {
    public static void main(String[] args) throws Exception {
        dbConnect db = new dbConnect();
        try (Connection c = db.getConnection()) {
            System.out.println("DB connection OK: " + (c != null && !c.isClosed()));
        }
    }
}
