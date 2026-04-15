public class Execution {
    private String execId;
    private String orderId;
    private int tradedQty;
    private double tradePrice;

    public Execution(String execId, String orderId, int tradedQty, double tradePrice) {
        this.execId = execId;
        this.orderId = orderId;
        this.tradedQty = tradedQty;
        this.tradePrice = tradePrice;
    }

    public String getExecId() { return execId; }
    public String getOrderId() { return orderId; }
    public int getTradedQty() { return tradedQty; }
    public double getTradePrice() { return tradePrice; }

    @Override
    public String toString() {
        return "Execution[ID=" + execId + ", Order=" + orderId +
               ", Qty=" + tradedQty + ", Price=" + tradePrice + "]";
    }
}
