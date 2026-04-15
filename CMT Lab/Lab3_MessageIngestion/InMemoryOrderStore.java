import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOrderStore {
    private ConcurrentHashMap<String, OrderPOJO> orders = new ConcurrentHashMap<>();

    public void addOrder(OrderPOJO order) {
        orders.put(order.getOrderId(), order);
    }

    public OrderPOJO getOrder(String orderId) {
        return orders.get(orderId);
    }

    public void removeOrder(String orderId) {
        orders.remove(orderId);
    }

    public int size() {
        return orders.size();
    }
}
