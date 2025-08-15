// Lesson 7 — Capstone Project
// BEFORE: Monolithic implementation mixing pricing, payment, persistence, notification, invoice
// Purpose: demonstrate SRP violations, high coupling, and poor testability
using System;

namespace Capstone.Before
{
	public class Customer { public string Email { get; set; } public string Card { get; set; } public bool IsVip { get; set; } }
	public class OrderItem { public string Sku { get; set; } public decimal Price { get; set; } public int Qty { get; set; } }
	public class Order { public int Id { get; set; } public Customer Customer { get; set; } public System.Collections.Generic.List<OrderItem> Items { get; set; } = new(); public decimal Total { get; set; } public string PaymentMethod { get; set; } }

	public class OrderService
	{
		public void PlaceOrder(Order order)
		{
			// 1) Price calculation (business logic in the same class)
			decimal total = 0m;
			foreach (var it in order.Items) total += it.Price * it.Qty;
			if (order.Customer.IsVip) total *= 0.9m; // VIP discount in-line
			order.Total = total;

			// 2) Payment (direct, concrete dependency)
			Console.WriteLine($"[Stripe] Charge card {order.Customer.Card} amount {total}");

			// 3) Persistence (direct DB code simulated)
			Console.WriteLine("[SQL] Insert order and items into database");

			// 4) Notification (direct SMTP)
			Console.WriteLine($"[SMTP] Send 'Order placed' to {order.Customer.Email}");

			// 5) Invoice (PDF generation + file IO)
			Console.WriteLine($"[PDF] Generate and save invoice for order {order.Id}");
		}
	}
}
