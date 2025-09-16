package oops_concept;
	
class A{
	
		public void m1() {
			int a=10;
			System.out.println(a);
		}
	}
	
class B extends A{
	
		public void m1() {
			int a = 20;
			System.out.println(a);
			super.m1();
		}
	}

public class MethodOverriding {
	
	public static void main(String[] args) {
		B obj = new B();
		obj.m1();

	}

}
