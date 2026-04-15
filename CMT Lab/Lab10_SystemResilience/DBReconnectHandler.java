import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBReconnectHandler {
    private static final String URL = "jdbc:mysql://localhost:3306/trading_system";
    private static final String USER = "root";
    private static final String PASS = "password";

    public Connection connectWithRetry() {
        int attempts = 0;
        while (true) {
            try {
                Connection conn = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("DB Connection established.");
                return conn;
            } catch (SQLException e) {
                attempts++;
                System.err.println("DB connection failed. Attempt " + attempts);
                try {
                    Thread.sleep(2000); // wait before retry
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
