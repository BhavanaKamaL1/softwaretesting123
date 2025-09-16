package oops_concept;

public class EmployeeObject {

	public static void main(String[] args) {
		
		EmployeeObject emp=new EmployeeObject();
		emp.empname="Bhavana";
		emp.empid=100;
		emp.empsalary=25000;
		emp.empdescription="Software Tester";
		emp.display();
		

	}
	
	String empname;
	int empid;
	int empsalary;
	String empdescription;
	
	public void display() {
		
		System.out.println("Employee name: "+empname);
		System.out.println("Employee id: "+empid);
		System.out.println("Employee salary: "+empsalary);
		System.out.println("Employee job description: "+empdescription);
	}

}
