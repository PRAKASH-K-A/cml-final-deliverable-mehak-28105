import java.util.*;

public class MatchingEngine {
    private OrderBook orderBook = new OrderBook();
    private List<TradeEvent> trades = new ArrayList<>();

    public void processOrder(Order order) {
        if (order.getSide() == '1') { // Buy
            matchBuyOrder(order);
        } else { // Sell
            matchSellOrder(order);
        }
        orderBook.cleanUp();
    }

    private void matchBuyOrder(Order buyOrder) {
        TreeMap<Double, List<Order>> sellOrders = orderBook.getSellOrders();
        Iterator<Map.Entry<Double, List<Order>>> it = sellOrders.entrySet().iterator();

        while (it.hasNext() && buyOrder.getQuantity() > 0) {
            Map.Entry<Double, List<Order>> entry = it.next();
            double sellPrice = entry.getKey();

            if (sellPrice <= buyOrder.getPrice()) {
                List<Order> sellers = entry.getValue();
                Iterator<Order> sellerIt = sellers.iterator();

                while (sellerIt.hasNext() && buyOrder.getQuantity() > 0) {
                    Order sellOrder = sellerIt.next();
                    int tradedQty = Math.min(buyOrder.getQuantity(), sellOrder.getQuantity());

                    trades.add(new TradeEvent(buyOrder.getOrderId(), sellOrder.getOrderId(), tradedQty, sellPrice));

                    buyOrder = new Order(buyOrder.getOrderId(), buyOrder.getCustomerId(),
                            buyOrder.getSymbol(), buyOrder.getSide(),
                            buyOrder.getQuantity() - tradedQty, buyOrder.getPrice());

                    sellOrder = new Order(sellOrder.getOrderId(), sellOrder.getCustomerId(),
                            sellOrder.getSymbol(), sellOrder.getSide(),
                            sellOrder.getQuantity() - tradedQty, sellOrder.getPrice());

                    if (sellOrder.getQuantity() == 0) sellerIt.remove();
                }
            }
        }
    }

    private void matchSellOrder(Order sellOrder) {
        TreeMap<Double, List<Order>> buyOrders = orderBook.getBuyOrders();
        Iterator<Map.Entry<Double, List<Order>>> it = buyOrders.entrySet().iterator();

        while (it.hasNext() && sellOrder.getQuantity() > 0) {
            Map.Entry<Double, List<Order>> entry = it.next();
            double buyPrice = entry.getKey();

            if (buyPrice >= sellOrder.getPrice()) {
                List<Order> buyers = entry.getValue();
                Iterator<Order> buyerIt = buyers.iterator();

                while (buyerIt.hasNext() && sellOrder.getQuantity() > 0) {
                    Order buyOrder = buyerIt.next();
                    int tradedQty = Math.min(sellOrder.getQuantity(), buyOrder.getQuantity());

                    trades.add(new TradeEvent(buyOrder.getOrderId(), sellOrder.getOrderId(), tradedQty, buyPrice));

                    sellOrder = new Order(sellOrder.getOrderId(), sellOrder.getCustomerId(),
                            sellOrder.getSymbol(), sellOrder.getSide(),
                            sellOrder.getQuantity() - tradedQty, sellOrder.getPrice());

                    buyOrder = new Order(buyOrder.getOrderId(), buyOrder.getCustomerId(),
                            buyOrder.getSymbol(), buyOrder.getSide(),
                            buyOrder.getQuantity() - tradedQty, buyOrder.getPrice());

                    if (buyOrder.getQuantity() == 0) buyerIt.remove();
                }
            }
        }
    }

    public List<TradeEvent> getTrades() {
        return trades;
    }
}

