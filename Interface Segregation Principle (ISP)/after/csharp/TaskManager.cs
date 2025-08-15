// ISP - AFTER: Small, focused interfaces. Each class implements only what it needs.
using System;

namespace ISP.After
{
    public class Task { public int Id { get; set; } public string Title { get; set; } }
    public class UserProfile { public string Name { get; set; } public string Email { get; set; } }

    public interface ITaskCreator { void CreateTask(Task t); }
    public interface ITaskAssigner { void AssignTask(int taskId, string userId); }
    public interface INotificationSender { void SendNotification(int userId, string message); }
    public interface IUserManager
    {
        void UpdateUserProfile(int userId, UserProfile profile);
        void ChangePassword(int userId, string newPassword);
    }

    // Only implements what it needs
    public class TaskService : ITaskCreator, ITaskAssigner
    {
        public void CreateTask(Task t) => Console.WriteLine($"Create task: {t.Title}");
        public void AssignTask(int taskId, string userId) => Console.WriteLine($"Assign task {taskId} to {userId}");
    }

    // Only implements what it needs
    public class NotificationService : INotificationSender
    {
        public void SendNotification(int userId, string message) => Console.WriteLine($"Send notification to {userId}: {message}");
    }

    // Only implements what it needs
    public class UserService : IUserManager
    {
        public void UpdateUserProfile(int userId, UserProfile profile) => Console.WriteLine($"Update profile for {userId}");
        public void ChangePassword(int userId, string newPassword) => Console.WriteLine($"Change password for {userId}");
    }
}

