package control_statements;

public class NestedIf {

	public static void main(String[] args) {
		
		int age = 10,weight =60;
		if(age>=18) {
			if(weight>50) {
				System.out.println("Eligible");
				
			}
			else {
				System.out.println("Ineligible");
			}
		}
		else {
			System.out.println("Invalid value");
			
		}
	}

}
