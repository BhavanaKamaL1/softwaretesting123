package methods;

public class WithoutParameterWithReturntype {

	public static void main(String[] args) {

		WithoutParameterWithReturntype m = new WithoutParameterWithReturntype();
		System.out.println("Multiply 2 numbers: "+m.mul());
		
	}
		
	public int mul() {
		
		int a=20,b=30,c;
		c=a*b;
		return c;
	}
}
