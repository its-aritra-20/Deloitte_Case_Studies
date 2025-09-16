package EmployeePayrollSystem;

public class EmployeeDriver {
	public static void main(String[] args) {
		PartTimeEmployee p1=new PartTimeEmployee("Aritra", "100");
		p1.show();
		p1.calculateSalary();
		FullTimeEmployee f1=new FullTimeEmployee("Chakraborty", "200");
		f1.show();
		f1.calculateSalary();
		Contract c1=new Contract("Lenovo", "300");
		c1.show();
		c1.calculateSalary();
		
		
	}
}
