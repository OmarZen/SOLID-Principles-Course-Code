// OCP - BEFORE: Behavior selected with if/else. Adding a new method requires
// modifying this class (closed for extension, open to bugs).
using System;

namespace OCP.Before
{
    public class Order
    {
        public string PaymentMethod { get; set; }
        public decimal Amount { get; set; }
    }

    public class PaymentService
    {
        public void Charge(Order order)
        {
            if (order.PaymentMethod == "CreditCard")
            {
                Console.WriteLine($"Charge credit card: {order.Amount}");
            }
            else if (order.PaymentMethod == "PayPal")
            {
                Console.WriteLine($"Charge PayPal: {order.Amount}");
            }
            else if (order.PaymentMethod == "BankTransfer")
            {
                Console.WriteLine($"Charge bank transfer: {order.Amount}");
            }
            else
            {
                Console.WriteLine("Unknown payment method");
            }
        }
    }
}
