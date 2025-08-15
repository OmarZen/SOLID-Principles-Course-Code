// Capstone — Simple concrete implementations (Java)
// Low-level details that depend on abstractions (DIP)
import java.util.*;

class VipDiscount implements DiscountStrategy { public double apply(Order o, double t){ return o.getCustomer().isVip() ? t * 0.9 : t; } }

interface DiscountStrategy { double apply(Order o, double baseTotal); }

class SimplePriceCalculator implements PriceCalculator {
    private final List<DiscountStrategy> discounts;
    public SimplePriceCalculator(List<DiscountStrategy> ds){ this.discounts = ds; }
    public double calculate(Order o){
        double total = 0; for (OrderItem it : o.getItems()) total += it.getPrice()*it.getQty();
        for (DiscountStrategy d : discounts) total = d.apply(o, total);
        return total;
    }
}

class StripeProcessor implements PaymentProcessor {
    public boolean canProcess(String method){ return "STRIPE".equals(method); }
    public void charge(Order o){ System.out.println("[Stripe] Charge " + o.getTotal()); }
}
class PaypalProcessor implements PaymentProcessor {
    public boolean canProcess(String method){ return "PAYPAL".equals(method); }
    public void charge(Order o){ System.out.println("[PayPal] Charge " + o.getTotal()); }
}

class InMemoryOrderRepository implements OrderRepository, InvoiceStore {
    public void save(Order o){ System.out.println("[Repo] Save order " + o.getId()); }
    public void saveInvoice(int orderId, byte[] pdf){ System.out.println("[Repo] Save invoice " + orderId + " (" + pdf.length + " bytes)"); }
}

class ConsoleNotifier implements Notifier { public void notify(Customer c, String m){ System.out.println("[Notify] " + c.getEmail() + ": " + m); } }
class SimpleInvoiceGenerator implements InvoiceGenerator { public byte[] generate(Order o){ return new byte[]{1,2,3}; } }
