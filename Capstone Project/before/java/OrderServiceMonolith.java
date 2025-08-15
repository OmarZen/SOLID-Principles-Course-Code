// Lesson 7 — Capstone Project
// BEFORE: Monolithic implementation mixing pricing, payment, persistence, notification, invoice
// Purpose: demonstrate SRP violations, high coupling, and poor testability
import java.util.*;

class Customer { private String email; private String card; private boolean vip; public String getEmail(){return email;} public void setEmail(String e){email=e;} public String getCard(){return card;} public void setCard(String c){card=c;} public boolean isVip(){return vip;} public void setVip(boolean v){vip=v;} }
class OrderItem { private String sku; private double price; private int qty; public String getSku(){return sku;} public void setSku(String s){sku=s;} public double getPrice(){return price;} public void setPrice(double p){price=p;} public int getQty(){return qty;} public void setQty(int q){qty=q;} }
class Order { private int id; private Customer customer; private List<OrderItem> items = new ArrayList<>(); private double total; private String paymentMethod; public int getId(){return id;} public void setId(int i){id=i;} public Customer getCustomer(){return customer;} public void setCustomer(Customer c){customer=c;} public List<OrderItem> getItems(){return items;} public double getTotal(){return total;} public void setTotal(double t){total=t;} public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String m){paymentMethod=m;} }

public class OrderServiceMonolith {
    public void placeOrder(Order order) {
        // 1) Price calculation
        double total = 0; for (OrderItem it : order.getItems()) total += it.getPrice() * it.getQty();
        if (order.getCustomer().isVip()) total *= 0.9; // VIP discount inline
        order.setTotal(total);

        // 2) Payment (direct, concrete)
        System.out.println("[Stripe] Charge card " + order.getCustomer().getCard() + " amount " + total);

        // 3) Persistence (direct SQL simulated)
        System.out.println("[SQL] Insert order and items into database");

        // 4) Notification (direct SMTP)
        System.out.println("[SMTP] Send 'Order placed' to " + order.getCustomer().getEmail());

        // 5) Invoice (PDF + IO)
        System.out.println("[PDF] Generate and save invoice for order " + order.getId());
    }
}
