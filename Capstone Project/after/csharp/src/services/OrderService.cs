// Capstone — OrderService orchestrator (C#)
// High cohesion: orchestrates; Low coupling: depends on abstractions via DI
using System;
using Capstone.After.Core;
using System.Linq;

namespace Capstone.After.Services
{
	public class OrderService
	{
		private readonly IPriceCalculator _price;
		private readonly IPaymentProcessor[] _payments; // OCP: add new processors without changes here
		private readonly IOrderRepository _repo;
		private readonly INotifier _notifier;
		private readonly IInvoiceGenerator _invoiceGen;
		private readonly IInvoiceStore _invoiceStore;

		public OrderService(IPriceCalculator price, IPaymentProcessor[] payments, IOrderRepository repo,
			INotifier notifier, IInvoiceGenerator invoiceGen, IInvoiceStore invoiceStore)
		{
			_price = price; _payments = payments; _repo = repo; _notifier = notifier; _invoiceGen = invoiceGen; _invoiceStore = invoiceStore;
		}

		public void PlaceOrder(Order order)
		{
			order.Total = _price.Calculate(order);
			var processor = _payments.FirstOrDefault(p => p.CanProcess(order.PaymentMethod));
			if (processor == null) throw new InvalidOperationException("No payment processor");
			processor.Charge(order);
			_repo.Save(order);
			_notifier.Notify(order.Customer, "Order placed");
			var pdf = _invoiceGen.Generate(order);
			_invoiceStore.SaveInvoice(order.Id, pdf);
		}
	}
}
