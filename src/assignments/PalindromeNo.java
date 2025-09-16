package assignments;

public class PalindromeNo {

	public static void main(String[] args) {
		int n = 23456;
		int rev=0,num;
		int temp=n;
		
		while(n!=0) {
			
			num=n%10;
			rev=rev*10+num;
			n=n/10;
		}
		
		if(temp==rev) {
			System.out.println("palindrome number");
		}
		else {
			System.out.println("not a palindrome number");
		}
		System.out.println(rev);
	}

}
