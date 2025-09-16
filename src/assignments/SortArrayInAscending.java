package assignments;

import java.util.Arrays;

public class SortArrayInAscending {

	public static void main(String[] args) {
		
		int a[] = {10,23,53,67,86,43,4,6,2};
		
		System.out.println("original array: "+Arrays.toString(a));
		
		Arrays.sort(a);
		System.out.println("Ascending Order: "+Arrays.toString(a));
	}

}
