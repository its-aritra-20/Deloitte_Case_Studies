package EmployeePayrollSystem;

public class FullTimeEmployee extends Employee{
	private int salary;
	FullTimeEmployee(String name, String eid) {
		super(name, eid);
		this.salary=10000;
	}
	public void calculateSalary() {
		setSalary(salary+2000);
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
