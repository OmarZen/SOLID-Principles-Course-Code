// Coupling & Cohesion - BEFORE (C#)
// High coupling: directly uses SQL/SMTP/PDF details.
// Low cohesion: mixes pricing, persistence, email, and PDF generation.
using System;

namespace CouplingCohesion.Before
{
	public class Order { public int Id { get; set; } public decimal Total { get; set; } public User User { get; set; } }
	public class User { public string Email { get; set; } }

	public class OrderService
	{
		public void PlaceOrder(Order order)
		{
			// calculate price (business logic)
			order.Total = 100m; // simplified

			// persist directly (simulated DB code)
			Console.WriteLine("[DB] Insert order into SQL database");

			// send email directly (simulated SMTP)
			Console.WriteLine($"[SMTP] Send email to {order.User.Email}");

			// generate invoice PDF (simulated)
			Console.WriteLine($"[PDF] Generate invoice for order {order.Id}");
		}
	}
}
