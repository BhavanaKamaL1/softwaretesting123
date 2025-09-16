package assignments;

public class CountPrgm {

	public static void main(String[] args) {
		
		int n=23456;
		int count=0;
		
		while(n!=0) {
			
			n=n/10;        					//2345
			//System.out.println(n);
			count++; 						//1,2,3,4,5
		}
		System.out.println(count);

	}

}
