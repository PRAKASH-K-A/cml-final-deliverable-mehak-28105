# Lab 5: Data Persistence and Audit Trail

## Objective
Persist order and trade data into MySQL for permanent storage, ensuring auditability and resilience.

## Steps Completed
- Created `orders` and `executions` tables in MySQL (`schema.sql`).
- Implemented `AsyncQueue.java` to decouple FIX callbacks from DB writes.
- Built `DBWriter.java` to consume orders from queue and insert into DB.
- Ensured all order attributes persisted correctly.
- Verified no slowdown during bursts of 100+ orders.

## Validation
1. Start MySQL and create `trading_system` database.
2. Run `schema.sql` to create tables.
3. Launch backend → orders enqueued into `AsyncQueue`.
4. `DBWriter` thread persists orders asynchronously.
5. Check DB: `SELECT * FROM orders;` → orders stored correctly.
