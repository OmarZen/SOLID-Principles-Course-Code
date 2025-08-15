## SOLID Principles Course (C# + Java)

A hands-on, example-driven course that teaches the SOLID principles and how to apply them to build maintainable, testable, and extensible software. Each lesson contains a short README, a simple "before" example showing a design smell, and a minimal "after" refactor that applies the principle. The capstone ties everything together in a small order-processing app.

- **YouTube Playlist**: [Add link here](https://youtu.be/YOUR-PLAYLIST-LINK)

### What you'll learn
- **Understand** each SOLID principle at a practical level
- **Spot** design smells (God classes, tight coupling, fat interfaces, fragile inheritance)
- **Refactor** code using small, focused steps (composition, interfaces, DI)
- **Test** high-level behavior using mocks/fakes thanks to decoupled designs
- **Apply** the principles to a small capstone project end-to-end

---

## Course Roadmap

- **Lesson 1: Introduction to SOLID**
  - Overview of SRP, OCP, LSP, ISP, DIP and why they matter
  - Code smell tour: God classes, tight coupling, brittle code
  - Files:
    - [Introduction/README.md](Introduction/README.md)
    - Before: C# [OrderProcessor.cs](Introduction/before/csharp/OrderProcessor.cs) · Java [OrderProcessor.java](Introduction/before/java/OrderProcessor.java)
    - After: C# [OrderService.cs](Introduction/after/csharp/OrderService.cs) · Java [OrderService.java](Introduction/after/java/OrderService.java)

- **Lesson 2: Single Responsibility Principle (SRP)**
  - A class should have one reason to change; split mixed concerns
  - Files:
    - [Single Responsibility/README.md](Single%20Responsibility/README.md)
    - Before: C# [EmailService.cs](Single%20Responsibility/before/csharp/EmailService.cs), [OrderManager.cs](Single%20Responsibility/before/csharp/OrderManager.cs)
      · Java [EmailService.java](Single%20Responsibility/before/java/EmailService.java), [OrderManager.java](Single%20Responsibility/before/java/OrderManager.java)
    - After: C# [TemplateManager.cs](Single%20Responsibility/after/csharp/TemplateManager.cs), [EmailSender.cs](Single%20Responsibility/after/csharp/EmailSender.cs), [NotificationService.cs](Single%20Responsibility/after/csharp/NotificationService.cs), [OrderService.cs](Single%20Responsibility/after/csharp/OrderService.cs)
      · Java [TemplateManager.java](Single%20Responsibility/after/java/TemplateManager.java), [NotificationService.java](Single%20Responsibility/after/java/NotificationService.java), [OrderService.java](Single%20Responsibility/after/java/OrderService.java)

- **Lesson 3: Open/Closed Principle (OCP)**
  - Open for extension, closed for modification; replace switches with polymorphism
  - Files:
    - [Open - Closed Principle (OCP)/README.md](Open%20-%20Closed%20Principle%20(OCP)/README.md)
    - Before: C# [PaymentService.cs](Open%20-%20Closed%20Principle%20(OCP)/before/csharp/PaymentService.cs) · Java [PaymentService.java](Open%20-%20Closed%20Principle%20(OCP)/before/java/PaymentService.java)
    - After: C# [Payment.cs](Open%20-%20Closed%20Principle%20(OCP)/after/csharp/Payment.cs) · Java [Payment.java](Open%20-%20Closed%20Principle%20(OCP)/after/java/Payment.java)

- **Lesson 4: Liskov Substitution Principle (LSP)**
  - Subtypes must honor base contracts; prefer composition to avoid fragile inheritance
  - Files:
    - [Liskov Substitution Principle (LSP)/README.md](Liskov%20Substitution%20Principle%20(LSP)/README.md)
    - Before: C# [Employee.cs](Liskov%20Substitution%20Principle%20(LSP)/before/csharp/Employee.cs), [Order.cs](Liskov%20Substitution%20Principle%20(LSP)/before/csharp/Order.cs)
      · Java [Employee.java](Liskov%20Substitution%20Principle%20(LSP)/before/java/Employee.java), [Order.java](Liskov%20Substitution%20Principle%20(LSP)/before/java/Order.java)
    - After: C# [Employee.cs](Liskov%20Substitution%20Principle%20(LSP)/after/csharp/Employee.cs), [Order.cs](Liskov%20Substitution%20Principle%20(LSP)/after/csharp/Order.cs)
      · Java [Employee.java](Liskov%20Substitution%20Principle%20(LSP)/after/java/Employee.java), [Order.java](Liskov%20Substitution%20Principle%20(LSP)/after/java/Order.java)

- **Lesson 5: Interface Segregation Principle (ISP)**
  - No client should be forced to depend on methods it does not use; split fat interfaces
  - Files:
    - [Interface Segregation Principle (ISP)/README.md](Interface%20Segregation%20Principle%20(ISP)/README.md)
    - Before: C# [TaskManager.cs](Interface%20Segregation%20Principle%20(ISP)/before/csharp/TaskManager.cs) · Java [TaskManager.java](Interface%20Segregation%20Principle%20(ISP)/before/java/TaskManager.java)
    - After: C# [TaskManager.cs](Interface%20Segregation%20Principle%20(ISP)/after/csharp/TaskManager.cs) · Java [TaskManager.java](Interface%20Segregation%20Principle%20(ISP)/after/java/TaskManager.java)

- **Lesson 6: Dependency Inversion Principle (DIP)**
  - High-level modules depend on abstractions; constructor injection; easy testing
  - Files:
    - [Dependency Inversion Principle (DIP)/README.md](Dependency%20Inversion%20Principle%20(DIP)/README.md)
    - Before: C# [OrderManagement.cs](Dependency%20Inversion%20Principle%20(DIP)/before/csharp/OrderManagement.cs) · Java [OrderManagement.java](Dependency%20Inversion%20Principle%20(DIP)/before/java/OrderManagement.java)
    - After: C# [OrderManagement.cs](Dependency%20Inversion%20Principle%20(DIP)/after/csharp/OrderManagement.cs) · Java [OrderManagement.java](Dependency%20Inversion%20Principle%20(DIP)/after/java/OrderManagement.java)

- **Bonus: Coupling & Cohesion**
  - Lower coupling via interfaces/DI; higher cohesion via SRP and composition
  - Files:
    - [Coupling & Cohesion/README.md](Coupling%20&%20Cohesion/README.md)
    - Before: C# [OrderService.cs](Coupling%20&%20Cohesion/before/csharp/OrderService.cs) · Java [UserManager.java](Coupling%20&%20Cohesion/before/java/UserManager.java)
    - After: C# [OrderService.cs](Coupling%20&%20Cohesion/after/csharp/OrderService.cs) · Java [UserServices.java](Coupling%20&%20Cohesion/after/java/UserServices.java)

- **Lesson 7: Capstone Project**
  - Build a small order processing app applying all principles end-to-end
  - Files:
    - [Capstone Project/README.md](Capstone%20Project/README.md)
    - Before: C# [OrderServiceMonolith.cs](Capstone%20Project/before/csharp/OrderServiceMonolith.cs) · Java [OrderServiceMonolith.java](Capstone%20Project/before/java/OrderServiceMonolith.java)
    - After (C#): Core [Contracts.cs](Capstone%20Project/after/csharp/src/core/Contracts.cs), Services [OrderService.cs](Capstone%20Project/after/csharp/src/services/OrderService.cs), Impl [Implementations.cs](Capstone%20Project/after/csharp/src/impl/Implementations.cs), App [Program.cs](Capstone%20Project/after/csharp/src/app/Program.cs)
    - After (Java): Core `capstone.core` ([Customer.java](Capstone%20Project/after/java/src/core/Customer.java), [OrderItem.java](Capstone%20Project/after/java/src/core/OrderItem.java), [Order.java](Capstone%20Project/after/java/src/core/Order.java)), Ports `capstone.core.ports` ([Contracts.java](Capstone%20Project/after/java/src/core/ports/Contracts.java)), Services `capstone.services` ([OrderService.java](Capstone%20Project/after/java/src/services/OrderService.java)), Impl `capstone.impl.*` ([discount/](Capstone%20Project/after/java/src/impl/discount), [price/](Capstone%20Project/after/java/src/impl/price), [payment/](Capstone%20Project/after/java/src/impl/payment), [repo/](Capstone%20Project/after/java/src/impl/repo), [notify/](Capstone%20Project/after/java/src/impl/notify), [invoice/](Capstone%20Project/after/java/src/impl/invoice)), App `capstone.app` ([Main.java](Capstone%20Project/after/java/src/app/Main.java))

---

## How to use this repo
- Browse each lesson’s README first
- Run the simple console examples (no external libraries needed)
- Compare before vs after to understand the refactor intent
- Try the exercises at the end of each README to practice

## Running the Capstone
- C# (manual wiring): run `Capstone Project/after/csharp/src/app/Program.cs`
- Java (manual wiring): set source root to `Capstone Project/after/java/src`, then run `capstone.app.Main`

## Placeholder links
- **YouTube Playlist**: [Add link here](https://youtu.be/YOUR-PLAYLIST-LINK)
- **Slides / Docs (optional)**: [Add link here](https://example.com)

Enjoy building clean, testable systems with SOLID. 🚀
