// LSP - AFTER: Order delegates to ShippingCalculator; substitutability holds.
interface ShippingCalculator { double calculate(Order o); }

class DefaultShippingCalculator implements ShippingCalculator {
	public double calculate(Order o) { return 10.0; }
}

class NoShippingCalculator implements ShippingCalculator {
	public double calculate(Order o) { return 0.0; }
}

public class Order {
	private double basePrice;
	private ShippingCalculator shipping;
	public Order(ShippingCalculator s) { this.shipping = s; }
	public double getTotalPrice() { return basePrice + shipping.calculate(this); }
	public double getBasePrice() { return basePrice; }
	public void setBasePrice(double p) { basePrice = p; }
}
