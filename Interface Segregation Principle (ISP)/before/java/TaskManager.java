// ISP - BEFORE: Fat interface forces implementers to provide unused methods.
// Classes must implement all methods even if they don't need them.

interface TaskManager {
    void createTask(Task t);
    void assignTask(int taskId, String userId);
    void sendNotification(int userId, String message);
    void updateUserProfile(int userId, UserProfile profile);
}

// Forced to implement unused methods
class TaskService implements TaskManager {
    public void createTask(Task t) { System.out.println("Create task: " + t.getTitle()); }
    public void assignTask(int taskId, String userId) { System.out.println("Assign task " + taskId + " to " + userId); }
    public void sendNotification(int userId, String message) { throw new UnsupportedOperationException("Not supported"); }
    public void updateUserProfile(int userId, UserProfile profile) { throw new UnsupportedOperationException("Not supported"); }
}

// Forced to implement unused methods
class NotificationService implements TaskManager {
    public void createTask(Task t) { throw new UnsupportedOperationException("Not supported"); }
    public void assignTask(int taskId, String userId) { throw new UnsupportedOperationException("Not supported"); }
    public void sendNotification(int userId, String message) { System.out.println("Send notification to " + userId + ": " + message); }
    public void updateUserProfile(int userId, UserProfile profile) { throw new UnsupportedOperationException("Not supported"); }
}

class Task { private String title; public String getTitle() { return title; } public void setTitle(String t) { title = t; } }
class UserProfile { private String name; private String email; public String getName() { return name; } public void setName(String n) { name = n; } public String getEmail() { return email; } public void setEmail(String e) { email = e; } }

