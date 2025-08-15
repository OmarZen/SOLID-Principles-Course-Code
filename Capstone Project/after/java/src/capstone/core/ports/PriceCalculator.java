package capstone.core.ports;

import capstone.core.Order;

public interface PriceCalculator {
    double calculate(Order o);
}


