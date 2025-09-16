package oops_concept;

public class EmployeeConstructor {
	
	int id;
	int salary;
	String designation;
	
	
	public EmployeeConstructor() {
		
		id=100;
		salary=30000;
		designation="Software Tester";
		
	}

	public static void main(String[] args) {
		
		EmployeeConstructor emp=new EmployeeConstructor();
		System.out.println("Employee id: "+emp.id);
		System.out.println("Employee salary: "+emp.salary);
		System.out.println("Employee designation: "+emp.designation);
	}

}
