import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DBWriter implements Runnable {
    private AsyncQueue<OrderPOJO> queue;

    public DBWriter(AsyncQueue<OrderPOJO> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/trading_system", "root", "password")) {

            while (true) {
                OrderPOJO order = queue.dequeue();
                String sql = "INSERT INTO orders (order_id, side, quantity, symbol, price) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, order.getOrderId());
                stmt.setString(2, String.valueOf(order.getSide()));
                stmt.setInt(3, order.getQuantity());
                stmt.setString(4, order.getSymbol());
                stmt.setDouble(5, order.getPrice());
                stmt.executeUpdate();

                System.out.println("Persisted Order: " + order);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
