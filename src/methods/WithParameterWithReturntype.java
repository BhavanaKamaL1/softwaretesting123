package methods;

public class WithParameterWithReturntype {

	public static void main(String[] args) {
		
		WithParameterWithReturntype m = new WithParameterWithReturntype();
		System.out.println("subtract numbers: "+m.sub(50, 30));

	}
	
	public int sub(int a,int b) {
		int c=a-b;
		return c;
	}

}
