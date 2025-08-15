package capstone.impl.invoice;

import capstone.core.Order;
import capstone.core.ports.InvoiceGenerator;

public class SimpleInvoiceGenerator implements InvoiceGenerator {
    public byte[] generate(Order o) { System.out.println("[PDF] Generate invoice for order " + o.getId()); return new byte[]{1,2,3}; }
}


