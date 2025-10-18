package com.flowControl;

import java.util.Scanner;

public class basicArthmeticOperationSwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter operand (+ , - , * , /): ");
		char ch = input.next().charAt(0);
		int a , b;
		
		switch (ch) {
		case '+':
			System.out.println("Enter first number: ");
			a = input.nextInt();
			System.out.println("Enter second number: ");
			b = input.nextInt();
			System.out.println("Addition: " + (a+b));
			break;
		case '-':
			System.out.println("Enter first number: ");
			a = input.nextInt();
			System.out.println("Enter second number: ");
			b = input.nextInt();
			System.out.println("Subtraction: " + (a-b));
			break;
		case '*':
			System.out.println("Enter first number: ");
			a = input.nextInt();
			System.out.println("Enter second number: ");
			b = input.nextInt();
			System.out.println("Multiplication: " + (a*b));
			break;
		case '/':
			System.out.println("Enter first number: ");
			a = input.nextInt();
			System.out.println("Enter second number: ");
			b = input.nextInt();
			System.out.println("Divide: " + (a/b));
			break;

		default:
			System.out.println("Enter the valid Operand");
			break;
		}
		input.close();
	}

}
