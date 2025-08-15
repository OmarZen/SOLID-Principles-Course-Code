// ISP - AFTER: Small, focused interfaces. Each class implements only what it needs.

interface TaskCreator { void createTask(Task t); }
interface TaskAssigner { void assignTask(int taskId, String userId); }
interface NotificationSender { void sendNotification(int userId, String message); }
interface UserManager {
    void updateUserProfile(int userId, UserProfile profile);
    void changePassword(int userId, String newPassword);
}

// Only implements what it needs
class TaskService implements TaskCreator, TaskAssigner {
    public void createTask(Task t) { System.out.println("Create task: " + t.getTitle()); }
    public void assignTask(int taskId, String userId) { System.out.println("Assign task " + taskId + " to " + userId); }
}

// Only implements what it needs
class NotificationService implements NotificationSender {
    public void sendNotification(int userId, String message) { System.out.println("Send notification to " + userId + ": " + message); }
}

// Only implements what it needs
class UserService implements UserManager {
    public void updateUserProfile(int userId, UserProfile profile) { System.out.println("Update profile for " + userId); }
    public void changePassword(int userId, String newPassword) { System.out.println("Change password for " + userId); }
}

class Task { private String title; public String getTitle() { return title; } public void setTitle(String t) { title = t; } }
class UserProfile { private String name; private String email; public String getName() { return name; } public void setName(String n) { name = n; } public String getEmail() { return email; } public void setEmail(String e) { email = e; } }

