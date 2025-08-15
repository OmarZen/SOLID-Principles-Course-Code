package capstone.impl.price;

import capstone.core.Order;
import capstone.core.OrderItem;
import capstone.core.ports.PriceCalculator;

public class SimplePriceCalculator implements PriceCalculator {
    public double calculate(Order o) {
        double total = 0; for (OrderItem it : o.getItems()) total += it.getPrice() * it.getQty();
        if (o.getCustomer().isVip()) total *= 0.9;
        return total;
    }
}


