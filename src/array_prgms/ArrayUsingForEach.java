package array_prgms;

import java.util.Scanner;

public class ArrayUsingForEach {

	public static void main(String[] args) {

		int a[][]=new int[2][3];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter numbers:");
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=sc.nextInt();	
			}
		}
		System.out.println("Print numbers:");
		
		for(int[] s:a) {   				//s[]=store values from a[]
			for(int r:s) {				//r is a tempvariale store values from s
			System.out.print(r+" ");
		
			}
			System.out.println(" ");
		}
	}

}
