// SRP - AFTER
// Each interface represents a single responsibility; OrderService composes them.
import java.util.*;

interface PaymentProcessor {

    void charge(Order o, double amount);
}

interface OrderRepository {

    void save(Order o);
}

interface Notifier {

    void notify(User u, String message);
}

public class OrderService {

    private final PaymentProcessor pay;
    private final OrderRepository repo;
    private final Notifier notifier;

    public OrderService(PaymentProcessor p, OrderRepository r, Notifier n) {
        this.pay = p;
        this.repo = r;
        this.notifier = n;
    }

    public void process(Order o) {
        double total = calc(o);
        pay.charge(o, total);
        repo.save(o);
        notifier.notify(o.getUser(), "Order placed");
    }

    private double calc(Order o) {
        double t = 0;
        for (OrderItem it : o.getItems()) {
            t += it.getPrice() * it.getQuantity();
        }
        return t;
    }
}

class OrderItem {

    private int quantity;
    private double price;

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int q) {
        quantity = q;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double p) {
        price = p;
    }
}

class Order {

    private int id;
    private User user;
    private List<OrderItem> items = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int i) {
        id = i;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User u) {
        user = u;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}

class User {

    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String e) {
        email = e;
    }
}
