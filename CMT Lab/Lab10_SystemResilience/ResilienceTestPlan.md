# Lab 10: System Resilience and Disruption Handling

## Test Scenarios
1. **Network Failure Simulation**
   - Kill FIX connection → verify reconnect logic.
   - Ensure ResendRequest (35=2) triggered on sequence gap.

2. **Database Outage**
   - Stop MySQL service → verify reconnect logic.
   - Orders queued until DB reconnect succeeds.

3. **Service Kill**
   - Kill main Order Service → passive peer takes over.
   - Verify continuity of FIX session.

## Expected Outcomes
- FIX session recovers without sequence reset.
- Database reconnect logic handles transient outages.
- Passive service resumes order processing seamlessly.

