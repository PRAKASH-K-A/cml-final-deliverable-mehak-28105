import java.util.*;

public class OrderBook {
    private TreeMap<Double, List<Order>> buyOrders = new TreeMap<>(Collections.reverseOrder());
    private TreeMap<Double, List<Order>> sellOrders = new TreeMap<>();

    public void addOrder(Order order) {
        TreeMap<Double, List<Order>> book = (order.getSide() == '1') ? buyOrders : sellOrders;
        book.computeIfAbsent(order.getPrice(), k -> new ArrayList<>()).add(order);
    }

    public TreeMap<Double, List<Order>> getBuyOrders() { return buyOrders; }
    public TreeMap<Double, List<Order>> getSellOrders() { return sellOrders; }

    public void cleanUp() {
        buyOrders.values().removeIf(List::isEmpty);
        sellOrders.values().removeIf(List::isEmpty);
    }
}
