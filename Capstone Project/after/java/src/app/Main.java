// Capstone — Composition Root (Java)
// Wires concrete implementations to interfaces and runs a demo
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<DiscountStrategy> ds = Arrays.asList(new VipDiscount());
        PriceCalculator price = new SimplePriceCalculator(ds);
        PaymentProcessor[] payments = new PaymentProcessor[]{ new StripeProcessor(), new PaypalProcessor() };
        OrderRepository repo = new InMemoryOrderRepository();
        Notifier notifier = new ConsoleNotifier();
        InvoiceGenerator invoiceGen = new SimpleInvoiceGenerator();
        InvoiceStore store = (InvoiceStore) repo;

        OrderService service = new OrderService(price, payments, repo, notifier, invoiceGen, store);

        Order order = new Order();
        order.setId(2001);
        Customer c = new Customer(); c.setEmail("cust@example.com"); c.setVip(true); c.setCard("****");
        order.setCustomer(c);
        order.setPaymentMethod("STRIPE");
        OrderItem it = new OrderItem(); it.setSku("SKU1"); it.setPrice(25.0); it.setQty(3);
        order.getItems().add(it);
        service.placeOrder(order);
    }
}
