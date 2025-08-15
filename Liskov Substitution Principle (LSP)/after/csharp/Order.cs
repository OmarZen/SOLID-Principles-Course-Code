// LSP - AFTER: Order composes a shipping calculator; total price semantics
// are stable regardless of which calculator is injected.
namespace LSP.After
{
	public interface IShippingCostCalculator { decimal Calculate(Order o); }

	public class DefaultShippingCalculator : IShippingCostCalculator
	{
		public decimal Calculate(Order o) => 10m;
	}

	public class NoShippingCalculator : IShippingCostCalculator
	{
		public decimal Calculate(Order o) => 0m;
	}

	public class Order
	{
		public decimal BasePrice { get; set; }
		private readonly IShippingCostCalculator _shipping;
		public Order(IShippingCostCalculator shipping) { _shipping = shipping; }
		public decimal GetTotalPrice() => BasePrice + _shipping.Calculate(this);
	}
}
