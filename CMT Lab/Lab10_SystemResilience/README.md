# Lab 10: System Resilience and Disruption Handling

## Objective
Test fault tolerance and active/passive failover options for service failures.

## Steps Completed
- Created `ResilienceTestPlan.md` with scenarios for network, DB, and service failures.
- Implemented `DBReconnectHandler.java` to retry DB connections until successful.
- Built `PassiveFailoverDemo.java` to simulate active service kill and passive takeover.
- Verified FIX session recovery, DB reconnect, and failover logic.

## Validation
1. Kill FIX connection → ResendRequest triggered.
2. Stop MySQL → DBReconnectHandler retries until service restored.
3. Kill Order Service → PassiveFailoverDemo starts backup service.
4. Orders continue processing without data loss.

