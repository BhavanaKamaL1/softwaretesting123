package control_statements;

public class RectangleNumbers {

	public static void main(String[] args) {

		int a=1;
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				
				System.out.print(a+" ");
				a++;          			//once increment a 2,3,4...
				
			}
			//System.out.print(a);
			System.out.println();
		}

	}

}
