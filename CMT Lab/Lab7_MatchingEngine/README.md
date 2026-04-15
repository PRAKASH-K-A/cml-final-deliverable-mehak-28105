# Lab 7: Matching Engine – Core Algorithms

## Objective
Implement price–time priority matching logic to match buy vs. sell orders, handle partial/multi-level fills, and generate trade events.

## Steps Completed
- Built `OrderBook.java` to store buy/sell orders.
- Implemented `MatchingEngine.java` with price–time priority logic.
- Added support for partial fills and multi-level fills.
- Created `TradeEvent.java` to record matched trades.

## Validation
1. Add buy and sell orders into the `MatchingEngine`.
2. Run `processOrder()` → trades generated at resting order price.
3. Verify:
   - Partial fills handled correctly.
   - Empty price levels cleaned up.
   - Trade events logged with correct quantity and price.
