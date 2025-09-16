package oops_concept;

class Car{
	
	public void speed() {
		System.out.println("Car speed");
	}
	public void power() {
		System.out.println("Car power");
	}
}

class Bmw extends Car{

	@Override
	public void speed() {
		System.out.println("Bmw speed");
		super.speed();
	}

	@Override
	public void power() {
		System.out.println("Bmw power");
		super.power();
	}
}

public class MethodOverride3 {

	public static void main(String[] args) {

		Bmw obj = new Bmw();
		obj.speed();
		obj.power();

	}

}
