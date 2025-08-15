// LSP - AFTER: Employee delegates to a SalaryCalculator strategy.
// Behavior is injected; substitutability is preserved.
namespace LSP.After
{
	public interface ISalaryCalculator { decimal Calculate(Employee e); }

	public class HourlySalaryCalculator : ISalaryCalculator
	{
		public decimal Calculate(Employee e) => e.HoursWorked * 10m;
	}

	public class FixedSalaryCalculator : ISalaryCalculator
	{
		private readonly decimal _fixed;
		public FixedSalaryCalculator(decimal fixedSalary) { _fixed = fixedSalary; }
		public decimal Calculate(Employee e) => _fixed;
	}

	public class Employee
	{
		public string Name { get; set; }
		public int HoursWorked { get; set; }
		private readonly ISalaryCalculator _calculator;
		public Employee(ISalaryCalculator calculator) { _calculator = calculator; }
		public decimal CalculateSalary() => _calculator.Calculate(this);
	}
}
