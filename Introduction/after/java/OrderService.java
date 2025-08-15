// Lesson 1 — Introduction to SOLID
// AFTER: Extracted responsibilities + interfaces + composition

interface OrderRepository { void save(Order o); }
interface EmailService { void send(User u, String subject, String body); }
interface InvoiceGenerator { byte[] generate(Order o); }
interface PricingService { double calculate(Order o); }

public class OrderService {
    private final OrderRepository repo;
    private final EmailService email;
    private final InvoiceGenerator invoice;
    private final PricingService pricing;

    public OrderService(OrderRepository r, EmailService e, InvoiceGenerator i, PricingService p) {
        this.repo = r; this.email = e; this.invoice = i; this.pricing = p;
    }

    public void place(Order o) {
        o.setTotal(pricing.calculate(o));
        repo.save(o);
        email.send(o.getUser(), "Order placed", "Your order " + o.getId() + " total is " + o.getTotal());
        byte[] pdf = invoice.generate(o);
        System.out.println("[PDF] " + pdf.length + " bytes generated for order " + o.getId());
    }
}

class Order { private int id; private double total; private User user; public int getId(){return id;} public void setId(int i){id=i;} public double getTotal(){return total;} public void setTotal(double t){total=t;} public User getUser(){return user;} public void setUser(User u){user=u;} }
class User { private String email; public String getEmail(){return email;} public void setEmail(String e){email=e;} }
