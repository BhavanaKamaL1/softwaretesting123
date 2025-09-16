package exam;

public class OddAndEven {

	public static void main(String[] args) {
		
		 int[] a= {1,2,34,54,634,33,22,4,99,5};
		 System.out.println("Even numbers are:");
		 for(int temp:a) {
			 if(temp%2==0) {
				 System.out.println(temp);
			 }
		 }
		
		 System.out.println("Odd numbers are:");
	     for(int temp:a) {
	        if(temp% 2!=0) {
	        	System.out.println(temp);
	        }
	    }
	        
	}

}
