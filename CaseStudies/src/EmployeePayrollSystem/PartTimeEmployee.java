package EmployeePayrollSystem;

public class PartTimeEmployee extends Employee{
	private int salary;
	public PartTimeEmployee(String name, String id) {
		super(name,id);
		salary=5000;
	}
	public void calculateSalary() {
		setSalary(salary+200);
		System.out.println("New salary:"+getSalary());
	}
	public void show() {
		System.out.println(getName()+" "+getEid()+" "+getSalary());
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
}
