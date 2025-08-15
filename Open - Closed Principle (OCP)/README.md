## Open / Closed Principle (OCP)

**OCP**: Software entities should be open for extension but closed for modification.

You should be able to add new behavior by adding new code (new classes), not by editing existing, tested classes.

### What this folder contains
- **before/**: OCP violations (if/switch decide behavior by type)
  - `before/csharp/PaymentService.cs`: `if/else` on `PaymentMethod`
  - `before/java/PaymentService.java`: `switch` on `paymentMethod`
- **after/**: OCP applied using Strategy + a simple registry (list of processors)
  - C#: `after/csharp/Payment.cs` — `IPaymentProcessor` + concrete processors + `PaymentService`
  - Java: `after/java/Payment.java` — `PaymentProcessor` + concrete processors + `PaymentService`

### Before (what was wrong)
- `PaymentService` selects behavior with `if/else` or `switch` based on payment type.
- Every time you add a new payment method, you must modify `PaymentService` → risk regressions and growth of a fragile class.

### After (how OCP was applied)
- Introduced an abstraction: `IPaymentProcessor` / `PaymentProcessor`.
- Created small implementations for each payment type (CreditCard, PayPal, Bank Transfer).
- `PaymentService` depends on a list of processors and delegates at runtime to the one that can handle the method.
- To add a new method (e.g., ApplePay): implement the interface and register it — no changes to `PaymentService`.

### Why this is better
- **Closed for modification**: `PaymentService` stays unchanged as you add methods.
- **Open for extension**: New processors are new classes.
- **Testable**: You can pass in fake processors to verify delegation logic.
- **Discoverable**: One abstraction documents the extension point.

### How to demo quickly
- Open any file in `before/` and see conditionals choosing behavior.
- Open `after/` and see an interface with small implementations; `PaymentService` loops over them.
- All output is console-based for simplicity (no external libs).

### Notes
- Use OCP where change is expected (e.g., payment types, export formats, pricing rules).
- Combine OCP with DIP (depend on interfaces) and SRP (each processor does one job).
