package oops_concept;


class Sweets{
	public void chocolate() {
		System.out.println("chocolater are my favorate");
	}
}
class Spices extends Sweets{
	public void biriyani() {
		System.out.println("Spicy biriyani is my favorate");
	}
}
class Salt extends Sweets{
	public void mango() {
		System.out.println("salted mango is my favorate");
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {

		System.out.println("1st child class is Spices");
		Spices s=new Spices();     
		s.biriyani();
		s.chocolate();
		System.out.println();
		
		System.out.println("2nd child class is Salt");
		Salt sa=new Salt();
		sa.chocolate();
		sa.mango();
		System.out.println();

	}

}
