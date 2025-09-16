package assignments;

import java.util.Arrays;

public class ReverseAnArray {

	public static void main(String[] args) {
		int a[] = {10,34,56,67,43,68,22,9};
		
		for(int i= 0;i<a.length/2;i++) {
			int reverse = a[i];
			a[i] =a[a.length-1-i];
			a[a.length-1-i]=reverse;
		}
		
		System.out.println(" " +Arrays.toString(a));
	}

}
