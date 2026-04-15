<h2>Live Order Grid</h2>
<table border="1">
  <tr>
    <th>Order ID</th>
    <th>Side</th>
    <th>Quantity</th>
    <th>Symbol</th>
    <th>Price</th>
  </tr>
  <tr *ngFor="let order of orders">
    <td>{{ order.orderId }}</td>
    <td>{{ order.side }}</td>
    <td>{{ order.quantity }}</td>
    <td>{{ order.symbol }}</td>
    <td>{{ order.price }}</td>
  </tr>
</table>
