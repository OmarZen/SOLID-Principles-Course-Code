// Coupling & Cohesion - AFTER (C#)
// Low coupling: depends on abstractions
// High cohesion: orchestrator that composes focused components
using System;

namespace CouplingCohesion.After
{
	public class Order { public int Id { get; set; } public decimal Total { get; set; } public User User { get; set; } }
	public class User { public string Email { get; set; } }

	public interface IOrderRepository { void Save(Order o); }
	public interface INotifier { void Notify(User u, string message); }
	public interface IInvoiceGenerator { byte[] Generate(Order o); }
	public interface IPriceCalculator { decimal Calculate(Order o); }

	public class OrderService
	{
		private readonly IOrderRepository _repo;
		private readonly INotifier _notifier;
		private readonly IInvoiceGenerator _invoice;
		private readonly IPriceCalculator _price;

		public OrderService(IOrderRepository repo, INotifier notifier, IInvoiceGenerator invoice, IPriceCalculator price)
		{
			_repo = repo; _notifier = notifier; _invoice = invoice; _price = price;
		}

		public void PlaceOrder(Order order)
		{
			order.Total = _price.Calculate(order);
			_repo.Save(order);
			_notifier.Notify(order.User, "Order placed");
			var pdf = _invoice.Generate(order);
			Console.WriteLine($"[PDF] {pdf.Length} bytes generated for order {order.Id}");
		}
	}
}
