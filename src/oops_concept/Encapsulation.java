package oops_concept;

/**
 * 
 */
class Student {
	
	private String name ;
	private String department;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
		Student s = new Student();
		s.setName("Bhavana");
		s.setDepartment("Testing");

		System.out.println(s.getName());
		System.out.println(s.getDepartment());
	}

}
