## Interface Segregation Principle (ISP)

No client should be forced to depend on methods it does not use. Prefer many small, specific interfaces over a single large, "fat" interface.

### What this folder contains
- **before/**: Fat interfaces that force implementers to provide unused methods
  - C#: `before/csharp/TaskManager.cs` — `ITaskManager` with 4 methods; classes throw exceptions for unused ones
  - Java: `before/java/TaskManager.java` — `TaskManager` interface; classes throw `UnsupportedOperationException`
- **after/**: Segregated interfaces that allow implementers to only provide needed methods
  - C#: `after/csharp/TaskManager.cs` — `ITaskCreator`, `ITaskAssigner`, `INotificationSender`, `IUserManager`
  - Java: `after/java/TaskManager.java` — `TaskCreator`, `TaskAssigner`, `NotificationSender`, `UserManager`

### Before (what was wrong)
- Single fat interface `ITaskManager`/`TaskManager` with 4 unrelated methods.
- `TaskService` only needs task operations but must implement notification and user methods.
- `NotificationService` only needs notifications but must implement task and user methods.
- Classes throw exceptions for methods they don't support → brittle and error-prone.

### After (how ISP was applied)
- Split the fat interface into 4 small, focused interfaces.
- Each class implements only the interfaces it needs:
  - `TaskService`: `ITaskCreator` + `ITaskAssigner`
  - `NotificationService`: `INotificationSender`
  - `UserService`: `IUserManager`
- No more exceptions or unused methods.

### Why this is better
- **Reduced coupling**: Classes depend only on operations they use.
- **Clearer contracts**: Each interface has a single, focused responsibility.
- **Easier testing**: Mock only the small interfaces needed.
- **Better evolution**: Adding new operations affects fewer implementers.

### Quick demo
- Before: open `before/...` and see classes throwing exceptions for unused methods.
- After: open `after/...` and see small interfaces with focused implementations.
- All examples use console output for simplicity.

### Tips
- Split interfaces when different clients use disjoint subsets of methods.
- Use interface naming that reflects roles/abilities.
- Avoid over-fragmentation — combine closely related methods.
- Provide default adapters when many implementers support multiple interfaces.

