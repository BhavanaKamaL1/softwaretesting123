package basics;

public class UnaryOperator {

	public static void main(String[] args) {
		
		int a = 25;
		
		//post-incremental:1st assign value then increment
		System.out.println("Post increment:" + a++);
		//pre-incremental:1st increment value then assign
		System.out.println("Pre increment:" + ++a);
		System.out.println(a);

		System.out.println("Post decrement:"+ a--);
		System.out.println("Pre decrement:" + --a);
		

	}

}
