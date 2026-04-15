# Lab 2: FIX Protocol Connectivity and Microservice Skeleton

## Objective
Implement a FIX Engine "Acceptor" using QuickFIX/J to establish a session with the MiniFix simulator.

## Steps Completed
- Created `order-service.cfg` with FIX 4.4 settings.
- Implemented `OrderApplication.java` with QuickFIX Application interface.
- Built `AppLauncher.java` to start the FIX Acceptor on port 9876.
- Configured MiniFix as Initiator with matching IDs.

## Validation
1. Run `AppLauncher.java` → should print "Order Service started. Listening on port 9876 ..."
2. Start MiniFix → connect to localhost:9876.
3. Logs should show:
   - Session Created
   - LOGON Success
   - Heartbeats exchanged
   - Incoming/Outgoing messages printed
