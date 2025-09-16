package array_prgms;

import java.util.Scanner;

public class ArrayPrgm3 {

	public static void main(String[] args) {

		float arr[]=new float[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter salary:");
		
		for(int i=0;i<5;i++) {
			arr[i]=sc.nextFloat();
		}
		System.out.println("Print salary");
		
		for(int i=0;i<5;i++) {
			System.out.println(arr[i]);
		}
	}

}
