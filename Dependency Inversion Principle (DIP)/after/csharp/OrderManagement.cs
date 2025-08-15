// DIP - AFTER: High-level depends on abstraction; concrete repos depend on abstraction too.
using System;
using System.Collections.Generic;

namespace DIP.After
{
	public class Order { public int Id { get; set; } public string Description { get; set; } }

	public interface IOrderRepository
	{
		IEnumerable<Order> FetchOrders();
	}

	public class MysqlOrderRepository : IOrderRepository
	{
		public IEnumerable<Order> FetchOrders()
		{
			yield return new Order { Id = 1, Description = "MySQL order" };
		}
	}

	public class MongoOrderRepository : IOrderRepository
	{
		public IEnumerable<Order> FetchOrders()
		{
			yield return new Order { Id = 2, Description = "Mongo order" };
		}
	}

	public class OrderManagementService
	{
		private readonly IOrderRepository _repo;
		public OrderManagementService(IOrderRepository repo) { _repo = repo; }
		public void ProcessOrders()
		{
			foreach (var o in _repo.FetchOrders())
			{
				Console.WriteLine($"Process order {o.Id}: {o.Description}");
			}
		}
	}
}
