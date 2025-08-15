// SRP - AFTER
// Single responsibility: only template management (load/update)
public class TemplateManager {
    public String load(String name) { return "[TEMPLATE " + name + "] {BODY}"; }
    public void update(String name, String html) { System.out.println("Update template " + name + " (simulated)"); }
}
