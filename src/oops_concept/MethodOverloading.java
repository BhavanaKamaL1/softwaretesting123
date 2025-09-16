package oops_concept;



public class MethodOverloading {
	
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	public void add(double a,double b,int c) {
		
		double d=a+b*c;
		System.out.println(d);
		
	}
	public void add(int a,double b) {
		
		double d=a+b;
		System.out.println(d);
	}


	public static void main(String[] args) {
		
		MethodOverloading obj = new MethodOverloading();
		obj.add(10, 20);
		obj.add(10.9, 11.11, 20);
		obj.add(11, 10.1);
		
	}

}
