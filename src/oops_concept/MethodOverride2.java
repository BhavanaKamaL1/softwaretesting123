package oops_concept;


class Parent{
	
	String name="abc";
	public void phone() {
		
		System.out.println("nokia");
	}
}

class Child extends Parent {
	
	public void phone() {
		System.out.println(super.name);
		System.out.println("iPhone");
		super.phone();
	}
}

public class MethodOverride2 {

	public static void main(String[] args) {
		
		Child obj = new Child();
		obj.phone();
		

	}

}
