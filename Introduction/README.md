## Introduction to SOLID Principles

SOLID is a set of five OO design principles that help you write code that is easier to understand, extend, test, and maintain.

- S — Single Responsibility Principle (SRP)
- O — Open/Closed Principle (OCP)
- L — Liskov Substitution Principle (LSP)
- I — Interface Segregation Principle (ISP)
- D — Dependency Inversion Principle (DIP)

### Why SOLID?
Common symptoms of poor design:
- God classes (many unrelated responsibilities)
- Tight coupling to concrete implementations (DB, SMTP, payment)
- Fragile code (small changes break many places)
- Duplicated logic
- Hard-to-test business logic entangled with I/O

How SOLID helps (short):
- SRP: one reason to change per class
- OCP: add behavior by extension, not modification
- LSP: subtypes honor base contracts
- ISP: small, role-specific interfaces
- DIP: high-level depends on abstractions

### Before/After sketch (Order example)
- BEFORE (`before/*/OrderProcessor.*`): one class calculates pricing, saves to DB, sends email, generates PDF
- AFTER (`after/*/OrderService.*`): responsibilities extracted and injected via interfaces

Architecture sketch
- OrderService (orchestrator)
  - PricingService (SRP)
  - OrderRepository (interface) → SqlOrderRepository (DIP)
  - EmailService (interface) → SmtpEmailService (DIP)
  - InvoiceGenerator (SRP)

Benefits
- Each unit has a single reason to change (SRP)
- High-level code decoupled from low-level details (DIP)
- Easier testing via mocks; easier extension without editing existing classes (OCP)

### Exercises
- Name two symptoms of a God class
- Why is scattering DB calls harmful? List two consequences
- From the before example, list three responsibilities to extract and why
- Explain how constructor injection improves testability (short)

### Notes
- SRP, OCP, and DIP often go together. Start with pragmatic splits; avoid over-fragmentation.
- When a class depends on interfaces, inject test doubles for fast unit tests.
