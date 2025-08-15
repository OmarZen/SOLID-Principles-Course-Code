// SRP - AFTER: Orchestrator that composes TemplateManager + EmailSender.
namespace SRP.After
{
    public class User { public string Email { get; set; } }
    public class Order { public int Id { get; set; } public string CustomerName { get; set; } public decimal Total { get; set; } }

    public class NotificationService
    {
        private readonly TemplateManager templates;
        private readonly EmailSender sender;

        public NotificationService(TemplateManager t, EmailSender s) { templates = t; sender = s; }

        public void NotifyOrder(User user, Order order)
        {
            var template = templates.Load("order_confirmation");
            var body = template.Replace("{BODY}", $"Order {order.Id} total {order.Total}");
            sender.Send(user.Email, "Order confirmed", body);
        }
    }
}
