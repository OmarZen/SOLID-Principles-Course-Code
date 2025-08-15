package capstone.impl.payment;

import capstone.core.Order;
import capstone.core.ports.PaymentProcessor;

public class StripeProcessor implements PaymentProcessor {
    public boolean canProcess(String method) { return "STRIPE".equals(method); }
    public void charge(Order o) { System.out.println("[Stripe] Charge card " + o.getCustomer().getCard() + " amount " + o.getTotal()); }
}


