// Capstone — Java AFTER (single-file, simple, SOLID-applied)
// This file replaces the monolith with small interfaces and simple implementations.
// It is intentionally minimal and console-based for easy teaching.

import java.util.*;

// --- Domain models ---
class Customer { private String email; private String card; private boolean vip;
    public String getEmail(){return email;} public void setEmail(String e){email=e;}
    public String getCard(){return card;} public void setCard(String c){card=c;}
    public boolean isVip(){return vip;} public void setVip(boolean v){vip=v;} }

class OrderItem { private String sku; private double price; private int qty;
    public String getSku(){return sku;} public void setSku(String s){sku=s;}
    public double getPrice(){return price;} public void setPrice(double p){price=p;}
    public int getQty(){return qty;} public void setQty(int q){qty=q;} }

class Order { private int id; private Customer customer; private List<OrderItem> items = new ArrayList<>(); private double total; private String paymentMethod;
    public int getId(){return id;} public void setId(int i){id=i;}
    public Customer getCustomer(){return customer;} public void setCustomer(Customer c){customer=c;}
    public List<OrderItem> getItems(){return items;}
    public double getTotal(){return total;} public void setTotal(double t){total=t;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String m){paymentMethod=m;} }

// --- Abstractions (interfaces) ---
interface PriceCalculator { double calculate(Order o); }
interface PaymentProcessor { boolean canProcess(String method); void charge(Order o); }
interface OrderRepository { void save(Order o); }
interface Notifier { void notify(Customer c, String message); }
interface InvoiceGenerator { byte[] generate(Order o); }

// --- Implementations ---
// SRP: only pricing responsibility
class SimplePriceCalculator implements PriceCalculator {
    public double calculate(Order o) {
        double total = 0; for (OrderItem it : o.getItems()) total += it.getPrice() * it.getQty();
        if (o.getCustomer().isVip()) total *= 0.9; // simple VIP discount
        return total;
    }
}

// OCP: add new processors by adding new classes; no changes to OrderService
class StripeProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "STRIPE".equals(method); }
    public void charge(Order o) { System.out.println("[Stripe] Charge card " + o.getCustomer().getCard() + " amount " + o.getTotal()); }
}
class PaypalProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "PAYPAL".equals(method); }
    public void charge(Order o) { System.out.println("[PayPal] Charge account amount " + o.getTotal()); }
}

// Persistence + Notification + Invoice kept minimal for demo
class InMemoryOrderRepository implements OrderRepository { public void save(Order o){ System.out.println("[Repo] Save order " + o.getId()); } }
class ConsoleNotifier implements Notifier { public void notify(Customer c, String m){ System.out.println("[Notify] " + c.getEmail() + ": " + m); } }
class SimpleInvoiceGenerator implements InvoiceGenerator { public byte[] generate(Order o){ System.out.println("[PDF] Generate invoice for order " + o.getId()); return new byte[]{1,2,3}; } }

// --- High-level service (DIP: depends on abstractions) ---
class OrderService {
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
        // calculate
        o.setTotal(price.calculate(o));
        // select processor (strategy)
        PaymentProcessor selected = null;
        for (PaymentProcessor p : processors) if (p.canProcess(o.getPaymentMethod())) { selected = p; break; }
        if (selected == null) throw new IllegalStateException("No payment processor for method: " + o.getPaymentMethod());
        // charge
        selected.charge(o);
        // persist
        repo.save(o);
        // notify
        notifier.notify(o.getCustomer(), "Order placed");
        // invoice
        invoiceGen.generate(o);
    }
}

// --- Composition root / demo ---
public class OrderAfter {
    public static void main(String[] args) {
        // Wire dependencies (manual DI)
        PriceCalculator price = new SimplePriceCalculator();
        List<PaymentProcessor> processors = Arrays.asList(new StripeProcessor(), new PaypalProcessor());
        OrderRepository repo = new InMemoryOrderRepository();
        Notifier notifier = new ConsoleNotifier();
        InvoiceGenerator invoiceGen = new SimpleInvoiceGenerator();

        OrderService service = new OrderService(price, processors, repo, notifier, invoiceGen);

        // Create a sample order
        Customer c = new Customer(); c.setEmail("cust@example.com"); c.setCard("****-****"); c.setVip(true);
        Order o = new Order(); o.setId(101); o.setCustomer(c); o.setPaymentMethod("STRIPE");
        OrderItem it = new OrderItem(); it.setSku("SKU1"); it.setPrice(20.0); it.setQty(3);
        o.getItems().add(it);

        service.placeOrder(o);
    }
}
