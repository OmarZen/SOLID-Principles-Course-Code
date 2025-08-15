// SRP - AFTER
// Orchestrator: composes TemplateManager + EmailSender
// Each class has one reason to change; this class wires them together
public class NotificationService {

    private TemplateManager templateMgr;
    private EmailSender sender;

    public NotificationService(TemplateManager t, EmailSender s) {
        templateMgr = t;
        sender = s;
    }

    public void notifyOrder(User user, Order order) {
        String template = templateMgr.load("order_confirmation");
        String body = template.replace("{BODY}", "Order " + order.getId() + " total " + order.getTotal());
        sender.send(user.getEmail(), "Order confirmed", body);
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

class Order {

    private int id;
    private String customerName;
    private double total;
    private User user;

    public int getId() {
        return id;
    }

    public void setId(int i) {
        id = i;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String c) {
        customerName = c;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double t) {
        total = t;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User u) {
        user = u;
    }
}

class EmailSender {

    public void send(String to, String subject, String body) {
        System.out.println("Email to " + to + ": " + subject + " -> " + body);
    }
}
