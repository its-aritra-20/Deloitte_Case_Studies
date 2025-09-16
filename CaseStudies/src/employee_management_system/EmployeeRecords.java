package employee_management_system;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EmployeeRecords {
	private Map<EmployeeKey,String> empR=Collections.synchronizedMap(new HashMap<EmployeeKey,String>());
	public void addEmp(String emp_id,String dept_id,String name) {
		EmployeeKey e=new EmployeeKey(emp_id,dept_id);
		if(empR.containsKey(e)) {
			System.out.println("Employee already exists");
			return;
		}
		empR.put(e,name);
	}
	public void getEmployee(String emp_id,String dept_id) {
		EmployeeKey e=new EmployeeKey(emp_id,dept_id);
		if(empR.containsKey(e)) {
			System.out.println("Employee credentials matched");
			System.out.println("emp_id: "+emp_id+" dept_id: "+dept_id+" Name: "+empR.get(e));
			return;
		}
		System.out.println("Invalid Credentials");
	}
	public void displayAll() {
		for(Map.Entry<EmployeeKey, String> ee:empR.entrySet()) {
			System.out.println(ee.getKey()+" Name: "+ee.getValue());
		}
	}
}

