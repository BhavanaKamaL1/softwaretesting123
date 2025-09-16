package oops_concept;

interface Bank1 {
	
	void interest();
	void withdtaw();
}

interface Bank2 {
	
	void details();
	void balance();
}

class ICICI implements Bank1,Bank2 {

	@Override
	public void details() {
		System.out.println("details");
		
	}

	@Override
	public void balance() {
		System.out.println("balance");
		
	}

	@Override
	public void interest() {
		System.out.println("interest");
		
	}

	@Override
	public void withdtaw() {
		System.out.println("withdraw");
		
	}
	
	
}

public class MultipleInheritance {

	public static void main(String[] args) {

		ICICI ob = new ICICI();
		ob.details();
		ob.balance();
		ob.interest();
		ob.withdtaw();
		

	}

}
