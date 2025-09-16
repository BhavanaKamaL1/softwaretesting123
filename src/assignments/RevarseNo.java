package assignments;

public class RevarseNo {

	public static void main(String[] args) {
		
		int n = 23456;
		int rev=0;
		int revarseno;
		
		while(n!=0) {
			revarseno = n%10;
			rev=rev*10+revarseno;
			n=n/10;
			
			
				
		}
		System.out.println(rev);
	}

}
