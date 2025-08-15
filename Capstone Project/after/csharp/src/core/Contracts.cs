// Capstone — Core contracts (C#)
// Small, focused interfaces used by high-level services (DIP + ISP)
using System.Collections.Generic;

namespace Capstone.After.Core
{
	public class Customer { public string Email { get; set; } public bool IsVip { get; set; } public string Card { get; set; } }
	public class OrderItem { public string Sku { get; set; } public decimal Price { get; set; } public int Qty { get; set; } }
	public class Order { public int Id { get; set; } public Customer Customer { get; set; } public List<OrderItem> Items { get; set; } = new(); public decimal Total { get; set; } public string PaymentMethod { get; set; } }

	// SRP: each interface has one responsibility
	public interface IPriceCalculator { decimal Calculate(Order o); }
	public interface IPaymentProcessor { bool CanProcess(string method); void Charge(Order o); }
	public interface IOrderRepository { void Save(Order o); }
	public interface IInvoiceStore { void SaveInvoice(int orderId, byte[] pdf); }
	public interface INotifier { void Notify(Customer c, string message); }
	public interface IInvoiceGenerator { byte[] Generate(Order o); }
}
