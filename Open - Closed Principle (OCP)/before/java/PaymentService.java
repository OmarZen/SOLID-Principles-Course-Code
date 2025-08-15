// OCP - BEFORE: switch on type. Each new method forces edits here.
public class PaymentService {
    public void charge(Order order) {
        switch (order.getPaymentMethod()) {
            case "CREDIT":
                System.out.println("Charge credit card: " + order.getAmount());
                break;
            case "PAYPAL":
                System.out.println("Charge PayPal: " + order.getAmount());
                break;
            case "BANK":
                System.out.println("Charge bank transfer: " + order.getAmount());
                break;
            case "BITCOIN":
                System.out.println("Charge Bitcoin: " + order.getAmount());
                break;
            default:
                System.out.println("Unknown payment method");
        }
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
