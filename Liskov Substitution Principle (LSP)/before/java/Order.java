// LSP - BEFORE: PickupOrder changes semantics by removing shipping cost,
// so substituting it can break clients expecting shipping > 0.
public class Order {
	private double basePrice;
	public double getBasePrice() { return basePrice; }
	public void setBasePrice(double p) { basePrice = p; }
	public double getTotalPrice() {
		return basePrice + calculateShipping();
	}
	protected double calculateShipping() { return 10.0; }
}

// Changes expected behavior by removing shipping cost
class PickupOrder extends Order {
	@Override
	protected double calculateShipping() { return 0.0; }
}

class DeliveryOrder extends Order {
	@Override
	protected double calculateShipping() { return 10.0; }
}
