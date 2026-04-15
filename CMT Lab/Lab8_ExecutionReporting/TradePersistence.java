import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TradePersistence {
    public static void persistTrade(String execId, String orderId, int qty, double price) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/trading_system", "root", "password")) {

            String sql = "INSERT INTO executions (exec_id, order_id, traded_qty, trade_price) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, execId);
            stmt.setString(2, orderId);
            stmt.setInt(3, qty);
            stmt.setDouble(4, price);
            stmt.executeUpdate();

            System.out.println("Persisted Trade: ExecID=" + execId + ", OrderID=" + orderId +
                               ", Qty=" + qty + ", Price=" + price);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
