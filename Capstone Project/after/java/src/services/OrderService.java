// Capstone — OrderService orchestrator (Java)
// High cohesion: orchestrates; Low coupling: depends on interfaces

public class OrderService {
    private final PriceCalculator price;
    private final PaymentProcessor[] payments; // OCP via strategy list
    private final OrderRepository repo;
    private final Notifier notifier;
    private final InvoiceGenerator invoiceGen;
    private final InvoiceStore invoiceStore;

    public OrderService(PriceCalculator price, PaymentProcessor[] payments, OrderRepository repo,
                        Notifier notifier, InvoiceGenerator invoiceGen, InvoiceStore invoiceStore) {
        this.price = price; this.payments = payments; this.repo = repo; this.notifier = notifier; this.invoiceGen = invoiceGen; this.invoiceStore = invoiceStore;
    }

    public void placeOrder(Order order) {
        order.setTotal(price.calculate(order));
        PaymentProcessor selected = null;
        for (PaymentProcessor p : payments) if (p.canProcess(order.getPaymentMethod())) { selected = p; break; }
        if (selected == null) throw new IllegalStateException("No payment processor");
        selected.charge(order);
        repo.save(order);
        notifier.notify(order.getCustomer(), "Order placed");
        byte[] pdf = invoiceGen.generate(order);
        invoiceStore.saveInvoice(order.getId(), pdf);
    }
}
