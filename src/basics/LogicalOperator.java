package basics;

public class LogicalOperator {

	public static void main(String[] args) {
		
		String username ="bhavana";
		String pwd ="bhavana@1";
		
		//satisfy both conditions
		System.out.println(username=="bhavana" && pwd=="bhavana@1");
		
		//satisfy atleast one
		System.out.println(username=="bhavana" || pwd=="havana");
		
		//get the false condition
		System.out.println(!(username=="bhavana"));
	
	}

}
