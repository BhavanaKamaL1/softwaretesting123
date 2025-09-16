package exam;

public class ClassRoom {

	int roll_no;
	String name;
	int marks;
	
	public void store(int roll_no,String name,int marks) {
		this.roll_no=roll_no;
		this.name=name;
		this.marks=marks;
		
	}
	
	public void display() {
		System.out.println("Roll Number: "+roll_no);
        System.out.println("Name: "+name);
        System.out.println("Mark: "+marks);
	}
	public static void main(String[] args) {
		ClassRoom cr =new ClassRoom();
		cr.store(10, "bhavana", 85);
		cr.display();

	}

}
