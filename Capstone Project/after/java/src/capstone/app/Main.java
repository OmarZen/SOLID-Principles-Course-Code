package capstone.app;

import capstone.core.*;
import capstone.core.ports.*;
import capstone.impl.invoice.*;
import capstone.impl.notify.*;
import capstone.impl.payment.*;
import capstone.impl.price.*;
import capstone.impl.repo.*;
import capstone.services.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        PriceCalculator price = new SimplePriceCalculator();
        List<PaymentProcessor> processors = Arrays.asList(new StripeProcessor(), new PaypalProcessor());
        OrderRepository repo = new InMemoryOrderRepository();
        Notifier notifier = new ConsoleNotifier();
        InvoiceGenerator invoiceGen = new SimpleInvoiceGenerator();

        OrderService service = new OrderService(price, processors, repo, notifier, invoiceGen);

        Customer c = new Customer(); c.setEmail("cust@example.com"); c.setCard("****-****"); c.setVip(true);
        Order o = new Order(); o.setId(101); o.setCustomer(c); o.setPaymentMethod("STRIPE");
        OrderItem it = new OrderItem(); it.setSku("SKU1"); it.setPrice(20.0); it.setQty(3);
        o.getItems().add(it);

        service.placeOrder(o);
    }
}


