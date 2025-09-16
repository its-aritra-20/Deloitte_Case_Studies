package employee_management_system;

public class EmployeeDriver {
	public static void main(String[] args) {
		EmployeeRecords employeeRegistry=new EmployeeRecords();
		employeeRegistry.addEmp("e10", "d10", "Aritra");
		employeeRegistry.addEmp("e10", "d11", "Aritra");
		employeeRegistry.addEmp("e10", "d10", "Aritra");
		employeeRegistry.addEmp("e10", "d10", "Aritra");
		employeeRegistry.addEmp("e10", "d10", "Aritra");
		employeeRegistry.addEmp("e12", "d12", "Arun");
		employeeRegistry.addEmp("e13", "d13", "Arjun");
		employeeRegistry.displayAll();
		employeeRegistry.getEmployee("e12", "e12");
		employeeRegistry.getEmployee("e12", "d12");
	}
}
