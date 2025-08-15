# Capstone Project — Small Order Processing App (SOLID end-to-end)

This capstone ties together SRP, OCP, LSP, ISP, and DIP in a single, small project. You start with a monolithic implementation and refactor step-by-step to a clean, testable architecture.

## Project
- Domain: order with items, simple price calculation, payment, persistence, notification, invoice
- Tech: simple console-based C# and Java code (no frameworks required)

## Structure
- `before/`
  - `csharp/OrderServiceMonolith.cs` — single class does pricing + payment + DB + email + invoice
  - `java/OrderServiceMonolith.java` — same idea in Java
- `after/`
  - `csharp/src/core` — contracts (interfaces + models) [SRP, ISP]
  - `csharp/src/services` — high-level orchestrators [SRP, DIP]
  - `csharp/src/impl` — concrete implementations [details depend on abstractions]
  - `csharp/src/app` — composition root (manual DI) [DIP]
  - `java/src/core` — domain models (`capstone.core`) and ports (`capstone.core.ports`)
  - `java/src/services` — orchestrators (`capstone.services`)
  - `java/src/impl` — concrete implementations (`capstone.impl.*` for discount/price/payment/repo/notify/invoice)
  - `java/src/app` — composition root (`capstone.app`)

## How the refactor maps to SOLID
- **SRP**: Split pricing, payment, persistence, notification, invoice into separate classes. Orchestrator only coordinates.
- **OCP**: Payment processors and discount strategies are open for extension via new classes; existing services remain unchanged.
- **LSP**: Prefer composition for varying behaviours (e.g., shipping strategies) to avoid subclass contract breakage (illustrated in earlier lessons).
- **ISP**: Small, role-specific interfaces: `IPriceCalculator`, `IPaymentProcessor`, `IOrderRepository`, `INotifier`, `IInvoiceGenerator`, `IInvoiceStore`.
- **DIP**: High-level `OrderService` depends on interfaces; low-level classes implement them. Composition root wires concrete types.

## Running the demo
- C#: open `after/csharp/src/app/Program.cs`. The code manually wires concrete implementations and runs `OrderService.PlaceOrder` with VIP discount and Stripe.
- Java: compile with your IDE or `javac` ensuring the source root is `after/java/src` and run `capstone.app.Main`. The code wires `capstone.impl.*` classes and runs `OrderService.placeOrder`.

## Step-by-step Guide
1) Start from `before/*` and review smells: SRP violations, concrete dependencies, hard-to-test flow.
2) Extract interfaces in `core/*`. Move domain models there.
3) Implement orchestrator in `services/*` that depends only on the interfaces.
4) Add concrete implementations in `impl/*` (Stripe/PayPal processors, in-memory repo, console notifier, simple invoice).
5) Add composition in `app/*` to wire everything. This is the only place that knows concrete classes.
6) Extend via OCP: add a new processor (e.g., Bitcoin) by implementing `IPaymentProcessor`/`PaymentProcessor` and registering it in `app/*`. No changes to `OrderService`.

## Testing (suggested)
- Unit test `OrderService` by injecting fakes/mocks for the interfaces and asserting the orchestration calls in order and with expected amounts.
- Integration test with `InMemoryOrderRepository` and a fake payment processor to run the full flow without external services.

## Notes
- Keep the example deterministic; all I/O is simulated via console writes.
- When teaching/recording, show before vs after side-by-side and focus on why each refactor improves design.
- This mirrors the course lessons: SRP → OCP → LSP → ISP → DIP applied in order.
