package oops_concept;

public class MethodOverloading3 {

	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,double b) {
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		MethodOverloading3 obj = new MethodOverloading3();
		obj.add(10, 20);
		obj.add(10, 30.18);

	}

}
