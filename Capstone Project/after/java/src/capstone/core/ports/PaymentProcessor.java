package capstone.core.ports;

import capstone.core.Order;

public interface PaymentProcessor {
    boolean canProcess(String method);
    void charge(Order o);
}


