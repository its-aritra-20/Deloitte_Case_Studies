package EmployeePayrollSystem;

public class Employee {
	private String name;
	private String eid;
	Employee(String name,String eid){
		this.eid=eid;
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEid() {
		return eid;
	}
	public void setEid(String eid) {
		this.eid = eid;
	}
	
	
}
