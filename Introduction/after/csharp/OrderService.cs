// Lesson 1 — Introduction to SOLID
// AFTER: Extracted responsibilities + abstractions + composition
using System;

namespace Intro.After
{
	public class Order { public int Id { get; set; } public decimal Total { get; set; } public User User { get; set; } }
	public class User { public string Email { get; set; } }

	public interface IOrderRepository { void Save(Order o); }
	public interface IEmailService { void Send(User u, string subject, string body); }
	public interface IInvoiceGenerator { byte[] Generate(Order o); }
	public interface IPricingService { decimal Calculate(Order o); }

	public class OrderService
	{
		private readonly IOrderRepository _repo;
		private readonly IEmailService _email;
		private readonly IInvoiceGenerator _invoice;
		private readonly IPricingService _pricing;

		public OrderService(IOrderRepository repo, IEmailService email, IInvoiceGenerator invoice, IPricingService pricing)
		{ _repo = repo; _email = email; _invoice = invoice; _pricing = pricing; }

		public void Place(Order o)
		{
			o.Total = _pricing.Calculate(o);
			_repo.Save(o);
			_email.Send(o.User, "Order placed", $"Your order {o.Id} total is {o.Total}");
			var pdf = _invoice.Generate(o);
			Console.WriteLine($"[PDF] {pdf.Length} bytes generated for order {o.Id}");
		}
	}
}
