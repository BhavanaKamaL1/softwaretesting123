package array_prgms;

import java.util.Scanner;

public class ArrayPrgm4 {

	public static void main(String[] args) {

		char arr[]=new char[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter salary:");
		
		for(int i=0;i<5;i++) {
			arr[i]=sc.next().charAt(0);
		}
		System.out.println("Print salary");
		
		for(int i=0;i<5;i++) {
			System.out.println(arr[i]);
		}	

	}

}
