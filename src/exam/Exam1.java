package exam;

class Student{
	public void mark() {
		System.out.println("show marks");
	}
	public void showDetails() {
		System.out.println("Show details");
	}
}

interface Principle{
	
	void resign();
	void rejoin();
}
class Teacher extends Student implements Principle{

	@Override
	public void resign() {
		System.out.println("2 teachers resigned");
		
	}

	@Override
	public void rejoin() {
		System.out.println("1 teacher rejoined");
		
	}
	public void department() {
		System.out.println("IT department");
	}
	
}
public class Exam1 {

	public static void main(String[] args) {
		Teacher t = new Teacher();
		t.mark();
		t.showDetails();
		t.resign();
		t.rejoin();
		t.department();

	}

}
