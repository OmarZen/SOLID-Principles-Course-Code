// Capstone — Simple concrete implementations (C#)
// These are low-level details that depend on the core abstractions (DIP)
using System;
using System.Collections.Generic;
using System.Linq;
using Capstone.After.Core;

namespace Capstone.After.Impl
{
	public class SimplePriceCalculator : IPriceCalculator
	{
		private readonly IEnumerable<IDiscountStrategy> _discounts;
		public SimplePriceCalculator(IEnumerable<IDiscountStrategy> discounts) { _discounts = discounts; }
		public decimal Calculate(Order o)
		{
			decimal total = o.Items.Sum(i => i.Price * i.Qty);
			foreach (var d in _discounts) total = d.Apply(o, total);
			return total;
		}
	}

	// OCP: add new discount strategies without changing calculator
	public interface IDiscountStrategy { decimal Apply(Order o, decimal baseTotal); }
	public class VipDiscount : IDiscountStrategy { public decimal Apply(Order o, decimal t) => o.Customer.IsVip ? t * 0.9m : t; }

	public class StripeProcessor : IPaymentProcessor
	{
		public bool CanProcess(string method) => method == "STRIPE";
		public void Charge(Order o) => Console.WriteLine($"[Stripe] Charge {o.Total}");
	}
	public class PaypalProcessor : IPaymentProcessor
	{
		public bool CanProcess(string method) => method == "PAYPAL";
		public void Charge(Order o) => Console.WriteLine($"[PayPal] Charge {o.Total}");
	}

	public class InMemoryOrderRepository : IOrderRepository, IInvoiceStore
	{
		public void Save(Order o) => Console.WriteLine($"[Repo] Save order {o.Id}");
		public void SaveInvoice(int orderId, byte[] pdf) => Console.WriteLine($"[Repo] Save invoice {orderId} ({pdf.Length} bytes)");
	}

	public class ConsoleNotifier : INotifier { public void Notify(Customer c, string m) => Console.WriteLine($"[Notify] {c.Email}: {m}"); }
	public class SimpleInvoiceGenerator : IInvoiceGenerator { public byte[] Generate(Order o) => new byte[] {1,2,3}; }
}
