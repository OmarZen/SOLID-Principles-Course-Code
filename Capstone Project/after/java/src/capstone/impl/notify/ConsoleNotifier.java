package capstone.impl.notify;

import capstone.core.Customer;
import capstone.core.ports.Notifier;

public class ConsoleNotifier implements Notifier {
    public void notify(Customer c, String m) { System.out.println("[Notify] " + c.getEmail() + ": " + m); }
}


