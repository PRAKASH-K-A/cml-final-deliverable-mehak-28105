# Lab 3: High-Volume Message Ingestion

## Objective
Handle `NewOrderSingle` FIX messages, reject invalid orders, and maintain responsiveness under stress.

## Steps Completed
- Implemented `OrderPOJO.java` to represent parsed FIX orders.
- Built `InMemoryOrderStore.java` (thread-safe) for storing active orders.
- Added `ExecutionReportHandler.java` to generate FIX Execution Reports.
- Valid orders → ExecutionReport(New).
- Invalid orders (negative qty/price) → ExecutionReport(Rejected).

## Validation
1. Send `NewOrderSingle` messages via MiniFix.
2. Orders parsed correctly (Tags 11, 54, 38, 55, 44).
3. Invalid orders rejected.
4. Execution Reports returned to client.
5. System remains responsive under 10–20 orders/sec stress test.
