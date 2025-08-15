// DIP - AFTER: High-level depends on abstraction; concrete repos implement it.
import java.util.*;

interface OrderRepository { List<Order> fetchOrders(); }

class MysqlOrderRepository implements OrderRepository {
    public List<Order> fetchOrders() {
        List<Order> list = new ArrayList<>();
        Order o = new Order(); o.setId(1); o.setDescription("MySQL order");
        list.add(o);
        return list;
    }
}

class MongoOrderRepository implements OrderRepository {
    public List<Order> fetchOrders() {
        List<Order> list = new ArrayList<>();
        Order o = new Order(); o.setId(2); o.setDescription("Mongo order");
        list.add(o);
        return list;
    }
}



// High-level service depends on abstraction
class OrderManagementService {
    private final OrderRepository repo;
    public OrderManagementService(OrderRepository repo) { this.repo = repo; }
    public void processOrders() {
        for (Order o : repo.fetchOrders()) {
            System.out.println("Process order " + o.getId() + ": " + o.getDescription());
        }
    }
}

class Order { private int id; private String description; public int getId(){return id;} public void setId(int i){id=i;} public String getDescription(){return description;} public void setDescription(String d){description=d;} }
