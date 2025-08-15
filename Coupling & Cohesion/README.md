## Coupling & Cohesion

Low coupling and high cohesion lead to code that is easier to change, test, reuse, and reason about.

### What this folder contains
- **before/**
  - C#: `before/csharp/OrderService.cs` — high coupling (DB/SMTP/PDF), low cohesion (many responsibilities in one class)
  - Java: `before/java/UserManager.java` — low cohesion (registration, login, reset, export in one class)
- **after/**
  - C#: `after/csharp/OrderService.cs` — high cohesion orchestrator; low coupling via interfaces (`IOrderRepository`, `INotifier`, `IInvoiceGenerator`, `IPriceCalculator`)
  - Java: `after/java/UserServices.java` — split services; low coupling via small interfaces (`Validator`, `UserRepository`, `Notifier`, `Exporter`, `AuthService`)

### Before (what was wrong)
- Classes mix unrelated responsibilities and call low-level details directly.
- Hard to change or test: touching one concern risks others; requires heavy setup.

### After (how it improved)
- Split responsibilities into focused components (SRP) and depend on abstractions (DIP/ISP).
- Orchestrators now compose smaller services and expose a simple, cohesive API.

### Why this is better
- **High cohesion**: each class does one clear job.
- **Low coupling**: business code depends on interfaces, not concrete details.
- **Testability**: replace collaborators with fakes/mocks in unit tests.

### Refactor techniques used
- SRP: split classes along responsibility boundaries.
- DIP + interfaces: invert dependencies; inject abstractions.
- Composition: assemble behavior via collaborators rather than inheritance.
- Facade/Adapter: hide subsystems and external APIs behind simple interfaces.

### Quick demo
- Open any file under `before/` to see all-in-one classes.
- Open the matching file under `after/` to see focused interfaces and composition.

### Tips
- Prefer data coupling (minimal parameters) and small, stable interfaces.
- Avoid global state and direct newing of low-level classes in business code.
- Don’t over-split; group closely related methods that naturally belong together.
