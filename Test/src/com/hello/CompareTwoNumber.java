package com.hello;

import java.util.Scanner;

public class CompareTwoNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		System.out.println("Enter num1: ");
		int num1 = input.nextInt();
		System.out.println("Enter num2: ");
		int num2 = input.nextInt();
		boolean isEqual = (num1 == num2);
		System.out.println(isEqual);
		boolean isGreater = (num1 > num2);
		System.out.println(isGreater);
		boolean isSmaller = (num1 < num2);
		System.out.println(isSmaller);
		input.close();
	}

}
