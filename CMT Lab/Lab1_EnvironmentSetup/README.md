# Lab 1: Environment Setup

## Objective
Set up CentOS/RedHat workstation with Java, MySQL, Angular, and QuickFIX/J.

## Steps Completed
- Installed Java 8+ (`java -version` verified).
- Installed MySQL (`systemctl status mysqld` shows running).
- Installed Node.js + Angular CLI (`ng new trading-ui` created).
- Installed QuickFIX/J libraries and added to IDE classpath.
- Installed MiniFix simulator (GUI opens successfully).

## Validation
Run `EnvCheck.java` → Output must show:
- Java version detected
- QuickFIX/J library functional
- Test message constructed

## Evidence
- Screenshot 1: Terminal showing `java -version` and MySQL running.
- Screenshot 2: IDE console running `EnvCheck.java`.
- Screenshot 3: MiniFix GUI + Angular default page (`http://localhost:4200`).
