// Single Responsibility Principle (SRP) - BEFORE
// This class mixes multiple responsibilities (SMTP connect, template render,
// logging, and sending). It has many reasons to change and is hard to test.
public class EmailService {
    public void sendEmail(String to, String subject, String body) {
        // Build SMTP (simulated)
        System.out.println("Connecting to SMTP server...");
        
        // Render template (simulated)
        String rendered = "[TEMPLATE] " + body;
        
        // Log (simulated)
        System.out.println("Log: sending '" + subject + "' to " + to);
        
        // Send (simulated)
        System.out.println("Send email: " + rendered);
    }

    public void updateTemplate(String templateId, String html) {
        // Update template (simulated)
        System.out.println("Template '" + templateId + "' updated (simulated)");
    }
}
