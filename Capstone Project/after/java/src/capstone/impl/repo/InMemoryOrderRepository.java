package capstone.impl.repo;

import capstone.core.Order;
import capstone.core.ports.OrderRepository;

public class InMemoryOrderRepository implements OrderRepository {
    public void save(Order o) { System.out.println("[Repo] Save order " + o.getId()); }
}


