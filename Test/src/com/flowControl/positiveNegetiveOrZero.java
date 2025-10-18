package com.flowControl;

import java.util.Scanner;

public class positiveNegetiveOrZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a Number: ");
		int a = input.nextInt();
		
		if(a > 0) {
			System.out.println("The given Number is Positive: " + a);
		}else if(a < 0) {
			System.out.println("The given Number is Negetive: " + a);
		}else {
			System.out.println("The Given number is Nutrel or Zero");
		}
		input.close();
	}

}
