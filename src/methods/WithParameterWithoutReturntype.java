package methods;

public class WithParameterWithoutReturntype {

	public static void main(String[] args) {

		WithParameterWithoutReturntype m = new WithParameterWithoutReturntype();
		m.div(100, 10);
	}
	
	public void div(int a,int b) {
		
		int c=a/b;
		System.out.println("Divide 2 numbers: "+c);
	}

}
