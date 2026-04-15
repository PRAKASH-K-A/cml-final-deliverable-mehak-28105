public class OrderPOJO {
    private String orderId;   // Tag 11
    private char side;        // Tag 54 (1=Buy, 2=Sell)
    private int quantity;     // Tag 38
    private String symbol;    // Tag 55
    private double price;     // Tag 44

    public OrderPOJO(String orderId, char side, int quantity, String symbol, double price) {
        this.orderId = orderId;
        this.side = side;
        this.quantity = quantity;
        this.symbol = symbol;
        this.price = price;
    }

    public String getOrderId() { return orderId; }
    public char getSide() { return side; }
    public int getQuantity() { return quantity; }
    public String getSymbol() { return symbol; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Order[ID=" + orderId + ", Side=" + side + ", Qty=" + quantity +
               ", Symbol=" + symbol + ", Price=" + price + "]";
    }
}
