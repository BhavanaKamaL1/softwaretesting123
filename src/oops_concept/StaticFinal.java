package oops_concept;

class School {
	
	final String schoolname = "CUSAT";
	static String department = "DDUKK" ;
	
}

public class StaticFinal {

	public static void main(String[] args) {
		
		System.out.println(School.department);
		System.out.println(School.department="MCA");
		System.out.println(School.department);
		School s = new School();
		System.out.println(s.schoolname);
		//System.out.println(s.schoolname="d");
		


	}

}
