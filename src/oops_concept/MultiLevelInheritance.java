package oops_concept;

class Human{
	public void intelligent() {
		System.out.println("Humans are intelligent");
	}
}
class Animal extends Human{
	public void wild() {
		System.out.println("Wild animals are daingerous");
	}
}
class Birds extends Animal{
	public void fly() {
		System.out.println("Birds are flying");
	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		Birds b=new Birds();
		b.intelligent();
		b.wild();
		b.fly();

	}

}
