package com.hello;

import java.util.Scanner;

public class GreaterBetweenThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		System.out.println("Enter num1: ");
		int a = input.nextInt();
		System.out.println("Enter num2: ");
		int b = input.nextInt();
		System.out.println("Enter num3: ");
		int c = input.nextInt();
		
		if(a > b && a > c) {
			System.out.println("A is greater: " + a);
		}else if(b > a && b > c) {
			System.out.println("B is greater: " + b);
		}else {
			System.out.println("C is greater: " + c);
		}
		input.close();
	}

}
