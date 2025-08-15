// ISP - BEFORE: Fat interface forces implementers to provide unused methods.
// Classes must implement all methods even if they don't need them.
using System;

namespace ISP.Before
{
    public class Task { public int Id { get; set; } public string Title { get; set; } }
    public class UserProfile { public string Name { get; set; } public string Email { get; set; } }

    public interface ITaskManager
    {
        void CreateTask(Task t);
        void AssignTask(int taskId, string userId);
        void SendNotification(int userId, string message);
        void UpdateUserProfile(int userId, UserProfile profile);
    }

    // Forced to implement unused methods
    public class TaskService : ITaskManager
    {
        public void CreateTask(Task t) => Console.WriteLine($"Create task: {t.Title}");
        public void AssignTask(int taskId, string userId) => Console.WriteLine($"Assign task {taskId} to {userId}");
        public void SendNotification(int userId, string message) => throw new NotImplementedException("Not supported");
        public void UpdateUserProfile(int userId, UserProfile profile) => throw new NotImplementedException("Not supported");
    }

    // Forced to implement unused methods
    public class NotificationService : ITaskManager
    {
        public void CreateTask(Task t) => throw new NotImplementedException("Not supported");
        public void AssignTask(int taskId, string userId) => throw new NotImplementedException("Not supported");
        public void SendNotification(int userId, string message) => Console.WriteLine($"Send notification to {userId}: {message}");
        public void UpdateUserProfile(int userId, UserProfile profile) => throw new NotImplementedException("Not supported");
    }
}

