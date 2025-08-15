// Capstone — Core contracts (Java)
// Small, focused interfaces used by high-level services (DIP + ISP)
import java.util.*;

class Customer { private String email; private boolean vip; private String card; public String getEmail(){return email;} public void setEmail(String e){email=e;} public boolean isVip(){return vip;} public void setVip(boolean v){vip=v;} public String getCard(){return card;} public void setCard(String c){card=c;} }
class OrderItem { private String sku; private double price; private int qty; public String getSku(){return sku;} public void setSku(String s){sku=s;} public double getPrice(){return price;} public void setPrice(double p){price=p;} public int getQty(){return qty;} public void setQty(int q){qty=q;} }
class Order { private int id; private Customer customer; private List<OrderItem> items = new ArrayList<>(); private double total; private String paymentMethod; public int getId(){return id;} public void setId(int i){id=i;} public Customer getCustomer(){return customer;} public void setCustomer(Customer c){customer=c;} public List<OrderItem> getItems(){return items;} public double getTotal(){return total;} public void setTotal(double t){total=t;} public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String m){paymentMethod=m;} }

interface PriceCalculator { double calculate(Order o); }
interface PaymentProcessor { boolean canProcess(String method); void charge(Order o); }
interface OrderRepository { void save(Order o); }
interface InvoiceStore { void saveInvoice(int orderId, byte[] pdf); }
interface Notifier { void notify(Customer c, String message); }
interface InvoiceGenerator { byte[] generate(Order o); }
