// Lesson 1 — Introduction to SOLID
// BEFORE: God class with mixed responsibilities (pricing, DB, email, PDF)
using System;

namespace Intro.Before
{
	public class Order { public int Id { get; set; } public decimal Total { get; set; } public User User { get; set; } }
	public class User { public string Email { get; set; } }

	public class OrderProcessor
	{
		private readonly Order _order;
		public OrderProcessor(Order order) { _order = order; }

		public decimal CalculateTotal()
		{
			// complex pricing logic (placeholder)
			Console.WriteLine("[Pricing] Calculate discounts, taxes, shipping");
			return 0m;
		}

		public void SaveToDb()
		{
			// direct DB access (simulated)
			Console.WriteLine("[DB] Save order to database");
		}

		public void SendConfirmation()
		{
			// SMTP send (simulated)
			Console.WriteLine($"[Email] Send confirmation to {_order.User.Email}");
		}

		public void GenerateInvoicePdf()
		{
			// PDF render (simulated)
			Console.WriteLine($"[PDF] Generate invoice for order {_order.Id}");
		}
	}
}
