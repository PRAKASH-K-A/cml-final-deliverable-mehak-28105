# Lab 4: Real-Time Frontend Integration (Angular)

## Objective
Build a responsive Angular UI that connects to the backend via WebSockets and renders live order data.

## Steps Completed
- Created Angular project `trading-ui`.
- Implemented `websocket.service.ts` to connect to backend WebSocket.
- Built `live-order-grid.component.ts` to subscribe and display incoming orders.
- Designed `live-order-grid.component.html` to render orders in a table.

## Validation
1. Start backend WebSocket server (`ws://localhost:8080/orders`).
2. Run Angular app: `ng serve`.
3. Open `http://localhost:4200` → Live Order Grid updates automatically when new orders arrive.
4. End-to-end flow works: FIX → OrderService → WebSocket → Angular UI.
