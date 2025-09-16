package array_prgms;

import java.util.Scanner;

public class ArrayPrgm1 {

	public static void main(String[] args) {
		
		String ar[]=new String[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 5 names:");
		
		
		for(int i=0;i<5;i++) {
			
			ar[i]=sc.next();
		}
		System.out.println("Names:");
		
		for(int i=0;i<5;i++) {
			
			System.out.println(ar[i]);
		}
		
	}

}
