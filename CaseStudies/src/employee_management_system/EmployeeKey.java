package employee_management_system;

import java.util.Objects;

public class EmployeeKey {
	private String emp_id;
	private String dept_id;
	public EmployeeKey(String emp_id, String dept_id) {
		super();
		this.emp_id = emp_id;
		this.dept_id = dept_id;
	}
	
	public boolean equals(Object obj) {
		if(this==obj) {
			return true;
		}
		if(obj==null || getClass()!=obj.getClass()) {
			return false;
		}
		EmployeeKey e=(EmployeeKey)obj;
		return emp_id==e.emp_id && dept_id==e.dept_id;
	}
	public int hashCode() {
		return Objects.hash(emp_id,dept_id);
	}
	
	public String getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	public String getDept_id() {
		return dept_id;
	}
	public void setDept_id(String dept_id) {
		this.dept_id = dept_id;
	}

	@Override
	public String toString() {
		return "EmployeeKey [emp_id=" + emp_id + ", dept_id=" + dept_id + "]";
	}
	
	
}
