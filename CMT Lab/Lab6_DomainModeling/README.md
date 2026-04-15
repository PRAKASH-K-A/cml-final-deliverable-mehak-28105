# Lab 6: Domain Modeling and Schema Optimization

## Objective
Refactor entity classes (Orders, Executions, Security, Customer) and finalize optimized database schema.

## Steps Completed
- Implemented Java domain models aligned with DB schema.
- Normalized schema for Orders, Executions, Security Master, Customer Master.
- Added foreign key relationships for referential integrity.
- Prepared foundational Order Book structure for matching logic.

## Validation
1. Compile entity classes in VS Code.
2. Run `schema_optimized.sql` in MySQL → tables created successfully.
3. Insert sample data into `customers` and `securities`.
4. Verify orders and executions reference valid customers and securities.
