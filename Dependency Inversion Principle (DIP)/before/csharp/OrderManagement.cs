// DIP - BEFORE: High-level service directly depends on a low-level concrete class
// Changing the data access requires modifying the service; hard to test.
using System;
using System.Collections.Generic;

namespace DIP.Before
{
	public class Order { public int Id { get; set; } public string Description { get; set; } }

	public class OrderDataAccess
	{
		public IEnumerable<Order> FetchOrders()
		{
			// Simulated DB fetch
			yield return new Order { Id = 1, Description = "Sample order" };
		}
	}

	public class OrderManagementService
	{
		private readonly OrderDataAccess _dataAccess;
		public OrderManagementService()
		{
			// Direct concrete dependency (violates DIP)
			_dataAccess = new OrderDataAccess();
		}

		public void ProcessOrders()
		{
			foreach (var o in _dataAccess.FetchOrders())
			{
				Console.WriteLine($"Process order {o.Id}: {o.Description}");
			}
		}
	}
}
