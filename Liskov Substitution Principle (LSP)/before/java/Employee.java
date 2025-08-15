// LSP - BEFORE: FullTimeEmployee overrides semantics (fixed salary),
// breaking the base contract that salary = hours * 10.
class Employee {
	protected String name;
	protected int hoursWorked;
	// contract: hours * 10
	double calculateSalary() {
		return hoursWorked * 10.0;
	}
}

// Violates LSP by changing semantics (ignores hours)
class FullTimeEmployee extends Employee {
	private double fixedSalary;
	@Override
	double calculateSalary() {
		return fixedSalary;
	}
	public void setFixedSalary(double s) { fixedSalary = s; }
}


class PartTimeEmployee extends Employee {
	@Override
	double calculateSalary() {
		return hoursWorked * 5.0;
	}
}