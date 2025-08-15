// LSP - BEFORE: Subclass changes observable semantics (ignores HoursWorked).
// Substituting FullTimeEmployee for Employee changes behavior.
using System;

namespace LSP.Before
{
	public class Employee
	{
		public string Name { get; set; }
		public int HoursWorked { get; set; }
		// contract: hours * 10
		public virtual decimal CalculateSalary()
		{
			return HoursWorked * 10m;
		}
	}

	// Violates LSP by changing semantics (ignores HoursWorked)
	public class FullTimeEmployee : Employee
	{
		public decimal FixedSalary { get; set; }
		public override decimal CalculateSalary()
		{
			return FixedSalary;
		}
	}
}
