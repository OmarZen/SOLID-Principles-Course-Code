## Dependency Inversion Principle (DIP)

High-level modules should not depend on low-level modules. Both should depend on abstractions. Abstractions should not depend on details; details should depend on abstractions.

### What this folder contains
- **before/**: High-level service directly constructs/depends on low-level class
  - C#: `before/csharp/OrderManagement.cs` — `OrderManagementService` creates `OrderDataAccess`
  - Java: `before/java/OrderManagement.java` — same direct dependency
- **after/**: High-level depends on an abstraction, concrete classes implement it; use constructor injection
  - C#: `after/csharp/OrderManagement.cs` — `IOrderRepository` + `MysqlOrderRepository`/`MongoOrderRepository` + injected into `OrderManagementService`
  - Java: `after/java/OrderManagement.java` — `OrderRepository` interface with multiple implementations + injection

### Before (what was wrong)
- Business logic creates and controls concrete dependencies (tight coupling).
- Switching DBs or implementations requires editing high-level code.
- Hard to unit-test without real databases or heavy setup.

### After (how DIP was applied)
- Extracted an abstraction that expresses what the service needs (`FetchOrders`).
- High-level `OrderManagementService` depends on the abstraction and receives it via constructor (DI).
- Concrete repositories implement the abstraction; they can be swapped without changing the service.

### Why this is better
- **Decoupled**: High-level code does not know or care about concrete details.
- **Extensible**: Add a new repository implementation without touching `OrderManagementService`.
- **Testable**: Inject a fake/mock `OrderRepository` in tests.

### Wiring (composition)
- At application startup, create the concrete repo (e.g., `new MysqlOrderRepository()`) and pass it to the service (`new OrderManagementService(repo)`).
- Framework DI containers can do this automatically, but manual wiring works too.

### Notes
- DIP works best together with SRP, OCP, and ISP.
- Keep abstractions small and focused on behavior the high-level module needs.
- Avoid leaking low-level details through the abstraction.
