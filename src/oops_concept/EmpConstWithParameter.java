package oops_concept;

public class EmpConstWithParameter {

	
	String empname;
	int empid;
	int salary;
	String designation;
	
	public EmpConstWithParameter(String empname,int empid,int salary,String designation) {
		
		this.empname=empname;
		this.empid=empid;
		this.salary=salary;
		this.designation=designation;
		
	}
	
	public void dispaly() {
		
		System.out.println("Employee id: "+empid);
		System.out.println("Enployee name: "+empname);
		System.out.println("Employee salary: "+salary);
		System.out.println("Employee designation: "+designation);
	}
	
	public static void main(String[] args) {

		EmpConstWithParameter emp = new EmpConstWithParameter("Bhavana",101,25000,"Software Engineer");
		emp.dispaly();
	}

}
