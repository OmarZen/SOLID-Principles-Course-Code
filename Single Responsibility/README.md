## Single Responsibility Principle (SRP)

**SRP**: A class should have only one reason to change (one responsibility).

### What this folder contains
- **before/**: Intentional SRP violations to show the problem
  - `before/csharp/EmailService.cs`: builds SMTP (simulated), renders templates, logs, and sends — all in one class
  - `before/csharp/OrderManager.cs`: calculates totals, charges payment, saves to DB (simulated), and sends email — all in one class
  - `before/java/EmailService.java` and `before/java/OrderManager.java`: same idea in Java
- **after/**: SRP applied with small, focused classes
  - C#: `after/csharp/TemplateManager.cs`, `after/csharp/EmailSender.cs`, `after/csharp/NotificationService.cs`
  - C#: `after/csharp/OrderService.cs` (uses `IPaymentProcessor`, `IOrderRepository`, `INotifier`)
  - Java: `after/java/TemplateManager.java`, `after/java/NotificationService.java`, `after/java/OrderService.java` (interfaces are package‑private in the same file for simplicity)

### Before (what was wrong)
- Classes did multiple unrelated jobs:
  - `EmailService`: template management + logging + transport
  - `OrderManager`: business logic (totaling) + payment + persistence + notification
- Result: many reasons to change the same class (SMTP config, template format, logging policy, DB schema, pricing rules, etc.). Harder to understand and to test.

### After (how SRP was applied)
- We split responsibilities into focused classes and composed them:
  - **TemplateManager**: only loads/updates templates
  - **EmailSender**: only sends emails (simulated with console output)
  - **NotificationService**: orchestrates template + sender
  - **OrderService**: orchestrates the flow; depends on abstractions (payment, repository, notifier)
- Each class now has a single reason to change.

### Why this is better
- **Clarity**: smaller classes are easier to read and understand
- **Local change**: update email transport without touching templates or orchestration
- **Testability**: you can mock `IPaymentProcessor`/`Notifier` (or Java equivalents) to unit test `OrderService` easily
- **Reusability**: `TemplateManager` and `EmailSender` can be reused elsewhere

### How to demo quickly
- Open any "before" file and see multiple responsibilities in one class
- Open the matching "after" files and see each class do one small job
- All operations are simulated with console prints so you can run without external dependencies

### Notes
- SRP is about "reasons to change". If two behaviors change for different reasons, separate them.
- We intentionally kept the examples minimal and console‑based to focus on structure, not frameworks or I/O.
