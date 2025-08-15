package capstone.core.ports;

import capstone.core.Customer;

public interface Notifier {
    void notify(Customer c, String message);
}


