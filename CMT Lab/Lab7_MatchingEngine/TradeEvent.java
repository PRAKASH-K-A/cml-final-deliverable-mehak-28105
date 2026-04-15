public class TradeEvent {
    private String buyOrderId;
    private String sellOrderId;
    private int quantity;
    private double price;

    public TradeEvent(String buyOrderId, String sellOrderId, int quantity, double price) {
        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {
        return "TradeEvent[Buy=" + buyOrderId + ", Sell=" + sellOrderId +
               ", Qty=" + quantity + ", Price=" + price + "]";
    }
}

