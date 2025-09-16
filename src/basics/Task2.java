package basics;

//Swap two numbers

public class Task2 {

	public static void main(String[] args) {

		
		int a = 20;
		int b = 30;
		int c;
		System.out.println("Before print a:" +a);
		System.out.println("Before print b:" +b);
		
		c = a;
		a = b;
		b = c;
		
		System.out.println("After print a:" +a);
		System.out.println("After print b:" +b);
	}

}
