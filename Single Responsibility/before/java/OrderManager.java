// Single Responsibility Principle (SRP) - BEFORE
// This class does many jobs: calculate total, charge, persist, and email.
// Multiple reasons to change => SRP violation.
public class OrderManager {

    public void process(Order o) {
        // calculate total
        double total = calc(o);

        // charge payment
        System.out.println("Charge payment: " + total);

        // save to DB
        System.out.println("Save order " + o.getId() + " to DB");

        // send confirmation email
        System.out.println("Send email to " + o.getUser().getEmail());
    }

    private double calc(Order o) {
        double t = 0;
        for (OrderItem it : o.getItems()) {
            t += it.getPrice() * it.getQuantity();
        }
        return t;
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
    private java.util.List<OrderItem> items = new java.util.ArrayList<>();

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

    public java.util.List<OrderItem> getItems() {
        return items;
    }

    public void setItems(java.util.List<OrderItem> it) {
        items = it;
    }
}
