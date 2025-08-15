// LSP - AFTER: Employee delegates to a SalaryCalculator strategy.
// Different behaviors do not change Employee's contract.
interface SalaryCalculator { double calculate(Employee e); }

class HourlySalaryCalculator implements SalaryCalculator {
	public double calculate(Employee e) { return e.getHoursWorked() * 10.0; }
}

class FixedSalaryCalculator implements SalaryCalculator {
	private double fixedAmount;
	public FixedSalaryCalculator(double fixed) { this.fixedAmount = fixed; }
	public double calculate(Employee e) { return fixedAmount; }
}

public class Employee {
	private String name;
	private int hoursWorked;
	private SalaryCalculator calculator;
	public Employee(SalaryCalculator c) { this.calculator = c; }
	public double calculateSalary() { return calculator.calculate(this); }
	public int getHoursWorked() { return hoursWorked; }
	public void setHoursWorked(int h) { hoursWorked = h; }
	public String getName() { return name; }
	public void setName(String n) { name = n; }
}
