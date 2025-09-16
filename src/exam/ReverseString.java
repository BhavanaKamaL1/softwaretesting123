package exam;

public class ReverseString {

	public static void main(String[] args) {
		
		String name= "Bhavana Kamal";
		String reverse=" ";
		int a = name.length()-1;
		
		while(a>=0) {
			reverse =reverse +name.charAt(a);
			a--;
		}
		System.out.println("Reverse a String: "+reverse);
	
	}

}
