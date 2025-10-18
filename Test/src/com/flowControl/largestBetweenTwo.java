package com.flowControl;

import java.util.Scanner;

public class largestBetweenTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter num1: ");
		int a = input.nextInt();
		System.out.println("Enter num2: ");
		int b = input.nextInt();
		
		if(a > b) {
			System.out.println("Num1 is greater");
		}else if(b > a) {
			System.out.println("Num2 is greater");
		}else {
			System.out.println("Both are Equal");
		}
		input.close();
	}

}
