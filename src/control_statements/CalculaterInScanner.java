package control_statements;

import java.util.Scanner;

public class CalculaterInScanner {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A: ");
		int a=sc.nextInt();
		System.out.println("Enter B: ");
		int b=sc.nextInt();
		System.out.println("Enter the operator (eg:+,-,*,/) :");
		char op=sc.next().charAt(0);
		
		switch(op) {
		
		case '+': System.out.println("Add "+a+" and "+b+" = " +(a+b));
		break;
		case '-': System.out.println("Subtract "+a+" and "+b+" = " +(a-b));
		break;
		case '*': System.out.println("Multiply "+a+" and "+b+" = " +(a*b));
		break;
		case '/': System.out.println("Divide "+a+" and "+b+" = " +(a/b));
		break;
		default: System.out.println("invalid");
		
		}

		

	}

}
