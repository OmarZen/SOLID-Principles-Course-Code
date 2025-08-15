package capstone.core.ports;

import capstone.core.Order;

public interface InvoiceGenerator {
    byte[] generate(Order o);
}


