package oops_concept;

interface BasicAnimal{
	
	void cat();
	void sleep();
	
}

class Monkey{
	
	public void jump() {
		System.out.println("monkey jumps");
	}
	public void bite() {
		System.out.println("monkey sleeps");
		
	}
}

class Humans extends Monkey implements BasicAnimal{

	@Override
	public void cat() {
		System.out.println("cats can run");
		
	}

	@Override
	public void sleep() {
		System.out.println("cats can sleep");
		
	}
	
	public void speak() {
		System.out.println("humans can speak");
	}
	
}


public class TaskInterface1 {

	public static void main(String[] args) {
			
		Humans h = new Humans();
		h.cat();
		h.sleep();
		h.jump();
		h.bite();
		h.speak();
	}

}
