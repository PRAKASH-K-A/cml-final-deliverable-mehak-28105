public class Order {
    private String orderId;
    private String customerId;
    private String symbol;
    private char side;       // 1=Buy, 2=Sell
    private int quantity;
    private double price;

    public Order(String orderId, String customerId, String symbol, char side, int quantity, double price) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.symbol = symbol;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public String getSymbol() { return symbol; }
    public char getSide() { return side; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Order[ID=" + orderId + ", Cust=" + customerId + ", Symbol=" + symbol +
               ", Side=" + side + ", Qty=" + quantity + ", Price=" + price + "]";
    }
}
