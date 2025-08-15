// DIP - BEFORE: High-level service directly depends on a low-level concrete class
// Changing data access requires modifying the service; hard to test.
import java.util.*;

class Order { private int id; private String description; public int getId(){return id;} public void setId(int i){id=i;} public String getDescription(){return description;} public void setDescription(String d){description=d;} }

class OrderDataAccess {
    public List<Order> fetchOrders() {
        List<Order> list = new ArrayList<>();
        Order o = new Order(); o.setId(1); o.setDescription("Sample order");
        list.add(o);
        return list;
    }
}

// High-level service depends on low-level concrete class
class OrderManagementService {
    private OrderDataAccess dataAccess = new OrderDataAccess(); // concrete dependency (violates DIP)
    public void processOrders() {
        for (Order o : dataAccess.fetchOrders()) {
            System.out.println("Process order " + o.getId() + ": " + o.getDescription());
        }
    }
}
