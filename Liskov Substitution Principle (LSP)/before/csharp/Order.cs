// LSP - BEFORE: PickupOrder removes shipping cost, changing base expectations.
namespace LSP.Before
{
	public class Order
	{
		public decimal BasePrice { get; set; }
		public virtual decimal GetTotalPrice()
		{
			return BasePrice + CalculateShipping();
		}
		protected virtual decimal CalculateShipping() => 10m; // default shipping
	}

	// Changes the expected behavior by removing shipping
	public class PickupOrder : Order
	{
		protected override decimal CalculateShipping() => 0m;
	}
}
