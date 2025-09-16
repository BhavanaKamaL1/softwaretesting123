package oops_concept;


abstract class Flipkart{
	
	abstract void cloths();
	
	public void electronics() {
		System.out.println("Buy electronics");
	}
}

class Cart extends Flipkart{

	@Override
	void cloths() {
		System.out.println("buy cloths");
	}
	
}

class Damage extends Flipkart{

	@Override
	void cloths() {
		System.out.println("buy damaged cloths");
		
	}
	
}

public class AbstractExample1 {

	public static void main(String[] args) {
		Cart c = new Cart();
		c.cloths();
		c.electronics();
		
		Damage d = new Damage();
		d.cloths();
		d.electronics();

	}

}
