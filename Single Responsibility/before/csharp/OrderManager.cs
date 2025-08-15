// SRP - BEFORE: This class calculates totals, charges, persists, and emails.
// Too many responsibilities in one place.
using System;
using System.Collections.Generic;

namespace SRP.Before
{
    public class User { public string Email { get; set; } }
    public class OrderItem { public int Quantity { get; set; } public decimal Price { get; set; } }
    public class Order { public int Id { get; set; } public User User { get; set; } public List<OrderItem> Items { get; set; } = new List<OrderItem>(); }

    public class OrderManager
    {
        public void Process(Order order)
        {
            // calculate total
            decimal total = CalculateTotal(order);
            
            // charge payment
            Console.WriteLine($"Charge payment: {total}");
            
            // save to DB
            Console.WriteLine($"Save order {order.Id} to DB");
            
            // send confirmation email
            Console.WriteLine($"Send email to {order.User.Email}");
        }

        private decimal CalculateTotal(Order order)
        {
            decimal total = 0;
            foreach (var it in order.Items) total += it.Price * it.Quantity;
            return total;
        }
    }
}
