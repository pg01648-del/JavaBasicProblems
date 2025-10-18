package com.flowControl;

import java.util.Scanner;

public class evenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int a = input.nextInt();
		
		if(a % 2 == 0) {
			System.out.println("Even");
		}else {
			System.out.println("Odd");
		}
		input.close();
	}

}
