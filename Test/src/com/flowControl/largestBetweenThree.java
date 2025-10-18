package com.flowControl;

import java.util.Scanner;

public class largestBetweenThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the first num: ");
		int a = input.nextInt();
		System.out.println("Enter the second num: ");
		int b = input.nextInt();
		System.out.println("Enter the third num: ");
		int c = input.nextInt();
		
		if(a > b && a > c) {
			System.out.println("First num is greatest: " + a);
		}else if(b > a && b > c) {
			System.out.println("Second num is greatest: " + b);
		}else if(c > a && c > b) {
			System.out.println("Third num is greatest: " + c);
		}else {
			System.out.println("All are Equal");
		}
		input.close();
	}

}
