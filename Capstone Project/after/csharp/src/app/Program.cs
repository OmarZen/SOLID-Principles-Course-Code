// Capstone — Composition Root (C#)
// Wires concrete implementations to abstractions and runs a demo
using System;
using Capstone.After.Core;
using Capstone.After.Services;
using Capstone.After.Impl;

namespace Capstone.After.App
{
	public class Program
	{
		public static void Main()
		{
			var discounts = new IDiscountStrategy[] { new VipDiscount() };
			var price = new SimplePriceCalculator(discounts);
			var payments = new IPaymentProcessor[] { new StripeProcessor(), new PaypalProcessor() };
			var repo = new InMemoryOrderRepository();
			var notifier = new ConsoleNotifier();
			var invoiceGen = new SimpleInvoiceGenerator();

			var orderService = new OrderService(price, payments, repo, notifier, invoiceGen, repo);

			var order = new Order { Id = 1001, Customer = new Customer { Email = "cust@example.com", IsVip = true, Card = "****" }, PaymentMethod = "STRIPE" };
			order.Items.Add(new OrderItem { Sku = "ABC", Price = 50m, Qty = 2 });
			orderService.PlaceOrder(order);
		}
	}
}
