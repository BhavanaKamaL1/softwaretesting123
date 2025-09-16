package control_statements;

public class LargestNumber {

	public static void main(String[] args) {

		
		int a = 80, b = 91, c = 30;
		
		if(a>b && a>c) 
		{
			System.out.println("A:" +a+ " is largest");
		}
		else if(b>a && b>c) 
		{
			System.out.println("B:" +b+ " is largest");
		}
		else 
		{
			System.out.println("C:" +c+ " is largest");
		}
	}

}
