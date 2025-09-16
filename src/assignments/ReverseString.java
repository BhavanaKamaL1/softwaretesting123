package assignments;

public class ReverseString {

	public static void main(String[] args) {
		String a = "Adams Apple";
		String reverse = " ";
		int b = a.length()-1;
		
		while(b>=0) {
			reverse = reverse +a.charAt(b);
			//System.out.println(b);
			b--;
		}
		System.out.println("Reverse String: " +reverse);
	}

}
