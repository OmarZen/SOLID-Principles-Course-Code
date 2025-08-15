// OCP - AFTER: Add new payment methods by creating new IPaymentProcessor classes.
// PaymentService stays unchanged and selects a processor at runtime.
using System;
using System.Collections.Generic;
using System.Linq;

namespace OCP.After
{
    public class Order
    {
        public string PaymentMethod { get; set; }
        public decimal Amount { get; set; }
    }

    public interface IPaymentProcessor
    {
        bool CanProcess(string method);
        void Process(Order order);
    }

    public class CreditCardProcessor : IPaymentProcessor
    {
        public bool CanProcess(string method) => method == "CreditCard";
        public void Process(Order order) => Console.WriteLine($"Charge credit card: {order.Amount}");
    }

    public class PaypalProcessor : IPaymentProcessor
    {
        public bool CanProcess(string method) => method == "PayPal";
        public void Process(Order order) => Console.WriteLine($"Charge PayPal: {order.Amount}");
    }

    public class BankTransferProcessor : IPaymentProcessor
    {
        public bool CanProcess(string method) => method == "BankTransfer";
        public void Process(Order order) => Console.WriteLine($"Charge bank transfer: {order.Amount}");
    }

    public class PaymentService
    {
        private readonly IEnumerable<IPaymentProcessor> _processors;
        public PaymentService(IEnumerable<IPaymentProcessor> processors) { _processors = processors; }
        public void Charge(Order order)
        {
            var processor = _processors.FirstOrDefault(p => p.CanProcess(order.PaymentMethod));
            if (processor == null) throw new InvalidOperationException("No processor");
            processor.Process(order);
        }
    }
}
