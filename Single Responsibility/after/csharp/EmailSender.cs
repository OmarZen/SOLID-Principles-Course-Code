// SRP - AFTER: Single responsibility for sending emails (simulated print).
using System;

namespace SRP.After
{
    public class EmailSender
    {
        public void Send(string to, string subject, string body)
        {
            Console.WriteLine($"Email to {to}: {subject} -> {body}");
        }
    }
}
