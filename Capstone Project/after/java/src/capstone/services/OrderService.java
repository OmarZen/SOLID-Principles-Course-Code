package capstone.services;

import capstone.core.Order;
import capstone.core.ports.InvoiceGenerator;
import capstone.core.ports.Notifier;
import capstone.core.ports.OrderRepository;
import capstone.core.ports.PaymentProcessor;
import capstone.core.ports.PriceCalculator;
import java.util.List;

public class OrderService {
    private final PriceCalculator price;
    private final List<PaymentProcessor> processors;
    private final OrderRepository repo;
    private final Notifier notifier;
    private final InvoiceGenerator invoiceGen;

    public OrderService(PriceCalculator price, List<PaymentProcessor> processors,
                        OrderRepository repo, Notifier notifier, InvoiceGenerator invoiceGen) {
        this.price = price; this.processors = processors; this.repo = repo; this.notifier = notifier; this.invoiceGen = invoiceGen;
    }

    public void placeOrder(Order o) {
        o.setTotal(price.calculate(o));
        PaymentProcessor selected = null;
        for (PaymentProcessor p : processors) if (p.canProcess(o.getPaymentMethod())) { selected = p; break; }
        if (selected == null) throw new IllegalStateException("No payment processor for method: " + o.getPaymentMethod());
        selected.charge(o);
        repo.save(o);
        notifier.notify(o.getCustomer(), "Order placed");
        invoiceGen.generate(o);
    }
}


