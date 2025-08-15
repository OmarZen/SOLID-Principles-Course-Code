package capstone.impl.payment;

import capstone.core.Order;
import capstone.core.ports.PaymentProcessor;

public class PaypalProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "PAYPAL".equals(method); }
    public void charge(Order o) { System.out.println("[PayPal] Charge account amount " + o.getTotal()); }
}


