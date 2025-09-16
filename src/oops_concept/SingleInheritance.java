package oops_concept;

class Cat{
	public void sleep() {
		System.out.println("Cats are sleeping");
	}
}

class Dog extends Cat{
	public void eat() {
		System.out.println("Dogs are eating");
	}
}
public class SingleInheritance {

	public static void main(String[] args) {

		Dog d=new Dog();
		d.eat();
		d.sleep();
	}

}
