## Liskov Substitution Principle (LSP)

Objects of a subtype must be usable anywhere objects of the base type are expected, without changing the desirable properties of the program. LSP is about behavior, not just method signatures.

### What this folder contains
- **before/**: Inheritance hierarchies that violate LSP
  - C#: `before/csharp/Employee.cs` — `FullTimeEmployee` overrides salary semantics
  - C#: `before/csharp/Order.cs` — `PickupOrder` removes shipping cost
  - Java: `before/java/Employee.java`, `before/java/Order.java` — same ideas
- **after/**: Composition-based designs that preserve a stable contract
  - C#: `after/csharp/Employee.cs` — `ISalaryCalculator` strategies; `Employee` delegates
  - C#: `after/csharp/Order.cs` — `IShippingCostCalculator` strategies; `Order` delegates
  - Java: `after/java/Employee.java`, `after/java/Order.java` — strategy interfaces + delegation

### Before (what was wrong)
- Subclasses changed observable semantics (ignored inputs, removed costs), so substituting the subclass for the base type changed behavior.
- Client code relying on base guarantees got surprises with specific subtypes.

### After (how LSP was applied)
- Moved varying behavior behind interfaces and injected them (Strategy + Composition).
- The public contract of `Employee.CalculateSalary()` / `Order.getTotalPrice()` remains stable; different behaviors are provided by injected collaborators.

### Why this is better
- **Behavioral compatibility**: Any `Employee` or `Order` instance obeys the same contract.
- **Extensible**: New salary/shipping policies are new classes, not new overrides.
- **Testable**: You can write contract tests once and run them for each strategy implementation.

### Quick demo
- Before: open `before/...` and see overrides change semantics.
- After: open `after/...` and see interfaces `ISalaryCalculator`/`IShippingCostCalculator` (C#) and `SalaryCalculator`/`ShippingCalculator` (Java) with simple implementations.
- All examples are console-level minimal to highlight design, not frameworks.

### Tips
- Do not strengthen preconditions or weaken postconditions in subtypes.
- Prefer composition when child behavior would change base semantics.
- Write contract tests for the base type and run them against all implementations.
