package oops_concept;

public class EmployeeMethods {
	
	int id;
	int salary;
	String designation;
	
	
	public void setValues(int id,int salary,String designation) {
		this.id=id;
		this.salary=salary;
		this.designation=designation;
	}

	public void display() {
		System.out.println("Employee id: "+id);
		System.out.println("Employee salary: "+salary);
		System.out.println("Employee designation: "+designation);
	}
	
	public static void main(String[] args) {

		EmployeeMethods emp = new EmployeeMethods();
		emp.setValues(201, 50000, "Software Tester");
		emp.display();
	}
	
	

}
