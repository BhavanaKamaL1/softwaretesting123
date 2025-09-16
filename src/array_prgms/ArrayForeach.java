package array_prgms;

import java.util.Scanner;

public class ArrayForeach {

	public static void main(String[] args) {

		String arr[]=new String[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter names");
		
		for(int i=0;i<5;i++) {
			
			arr[i]=sc.next();
		}
		System.out.println("Print names");

		for(String a:arr) {
			System.out.println(a);
		}

	}

}
