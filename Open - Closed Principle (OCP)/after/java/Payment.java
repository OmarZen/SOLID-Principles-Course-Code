// OCP - AFTER: Add new processors by implementing PaymentProcessor and
// registering them; PaymentService remains closed to modification.
import java.util.*;

interface PaymentProcessor {
    boolean canProcess(String method);
    void process(Order order);
}

class CreditCardProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "CREDIT".equals(method); }
    public void process(Order order) { System.out.println("Charge credit card: " + order.getAmount()); }
}

class PaypalProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "PAYPAL".equals(method); }
    public void process(Order order) { System.out.println("Charge PayPal: " + order.getAmount()); }
}

class BankTransferProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "BANK".equals(method); }
    public void process(Order order) { System.out.println("Charge bank transfer: " + order.getAmount()); }
}

class BitcoinProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "BITCOIN".equals(method); }
    public void process(Order order) { System.out.println("Charge Bitcoin: " + order.getAmount()); }
}

class PaymentService {
    private final List<PaymentProcessor> processors;
    public PaymentService(List<PaymentProcessor> processors) { this.processors = processors; }

    public void charge(Order order) {
        for (PaymentProcessor p : processors) {
            if (p.canProcess(order.getPaymentMethod())) {
                p.process(order);
                return;
            }
        }
        throw new IllegalStateException("No payment processor found");
    }
}

class Order {
    private String paymentMethod;
    private double amount;
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String m) { paymentMethod = m; }
    public double getAmount() { return amount; }
    public void setAmount(double a) { amount = a; }
}
