// SRP - AFTER: Service depends on abstractions; each collaborator has one job.
using System.Collections.Generic;

namespace SRP.After
{
    public class User { public string Email { get; set; } }
    public class OrderItem { public int Quantity { get; set; } public decimal Price { get; set; } }
    public class Order { public int Id { get; set; } public User User { get; set; } public List<OrderItem> Items { get; set; } = new List<OrderItem>(); }

    public interface IPaymentProcessor { void Charge(Order order, decimal amount); }
    public interface IOrderRepository { void Save(Order order); }
    public interface INotifier { void Notify(User user, string message); }

    public class OrderService
    {
        private readonly IPaymentProcessor payment;
        private readonly IOrderRepository repo;
        private readonly INotifier notifier;

        public OrderService(IPaymentProcessor p, IOrderRepository r, INotifier n) { payment = p; repo = r; notifier = n; }

        public void Process(Order order)
        {
            decimal total = CalculateTotal(order);
            payment.Charge(order, total);
            repo.Save(order);
            notifier.Notify(order.User, "Order placed");
        }

        private decimal CalculateTotal(Order order)
        {
            decimal total = 0;
            foreach (var it in order.Items) total += it.Price * it.Quantity;
            return total;
        }
    }
}
