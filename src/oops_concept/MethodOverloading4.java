package oops_concept;

public class MethodOverloading4 {

	public void add(int a,double b) {
		double c= a+b;
		System.out.println(c);
	}
	
	public void add(double a,int b) {
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		MethodOverloading4 obj = new MethodOverloading4();
		obj.add(44, 4.60);
		obj.add(70.22, 10);

	}

}
