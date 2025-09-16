package oops_concept;

class Member {
	
	String name2;
	int age3;
	String address4;
	int salary;
	
	public void printdetails() {
		System.out.println(name2);
		System.out.println(age3);
		System.out.println(address4);
		System.out.println(salary);
	}
}

class Worker extends Member{
	String specialization;
}

class Manager extends Member {
	String department;
	
	
}


public class TaskInheritance {

	public static void main(String[] args) {
		Worker w=new Worker();
		w.specialization="testing";
		w.name2="bhavana";
		w.age3=25;
		w.address4="vaikom";
		w.salary=30000;
		w.printdetails();
		System.out.println(w.specialization);
		
		System.out.println();
		Manager m = new Manager();
		m.department="IT";
		m.name2="Kamal";
		m.age3=45;
		m.address4="vaikom";
		m.salary=60000;
		m.printdetails();
		System.out.println(m.department);
	}

}
