// Lesson 1 — Introduction to SOLID
// BEFORE: God class with mixed responsibilities (pricing, DB, email, PDF)
public class OrderProcessor {
    private Order order;
    public OrderProcessor(Order order) { this.order = order; }

    public double calculateTotal() {
        System.out.println("[Pricing] Calculate discounts, taxes, shipping");
        return 0.0;
    }

    public void saveToDb() {
        System.out.println("[DB] Save order to database");
    }

    public void sendConfirmation() {
        System.out.println("[Email] Send confirmation to " + order.getUser().getEmail());
    }

    public void generateInvoicePdf() {
        System.out.println("[PDF] Generate invoice for order " + order.getId());
    }
}

class Order { private int id; private double total; private User user; public int getId(){return id;} public void setId(int i){id=i;} public double getTotal(){return total;} public void setTotal(double t){total=t;} public User getUser(){return user;} public void setUser(User u){user=u;} }
class User { private String email; public String getEmail(){return email;} public void setEmail(String e){email=e;} }
