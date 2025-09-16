package assignments;

public class LargestInArray {

	public static void main(String[] args) {
		int [] a = {10,20,34,74,54,45};
		int largest = a[0];
		
		for(int i=1;i<a.length;i++) {
			
			if(a[i]>largest) {
				largest=a[i];
			}
		}
		
		System.out.println("Largest number in an array: " +largest);
	}

}
