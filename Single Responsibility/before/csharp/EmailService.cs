// SRP - BEFORE: This class mixes SMTP setup, template rendering, logging, and sending.
// Multiple reasons to change => SRP violation.
using System;

namespace SRP.Before
{
    public class EmailService
    {
        public void SendEmail(string to, string subject, string body)
        {
            // Build SMTP (simulated)
            Console.WriteLine("Connecting to SMTP server...");

            // Render template (simulated)
            string rendered = "[TEMPLATE] " + body;

            // Log (simulated)
            Console.WriteLine($"Log: sending '{subject}' to {to}");

            // Send (simulated)
            Console.WriteLine($"Send email: {rendered}");
        }

        public void UpdateTemplate(string templateId, string html)
        {
            // Update template (simulated)
            Console.WriteLine($"Template '{templateId}' updated (simulated)");
        }
    }
}
