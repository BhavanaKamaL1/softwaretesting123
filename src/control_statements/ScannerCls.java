package control_statements;

import java.util.Scanner;

public class ScannerCls {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age:");
		int age=sc.nextInt();
		System.out.println("Enter name:");
		String name=sc.next();
		System.out.println("Enter the character:");
		char ch=sc.next().charAt(0);
		System.out.println("Enter your salary:" );
		float salary=sc.nextFloat();
	}

}
