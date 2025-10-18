package com.flowControl;

import java.util.Scanner;

public class eligibleForVote {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the age: ");
		int age = input.nextInt();
		
		if(age > 0) {
			if(age >= 18) {
				System.out.println("Eligible for Vote");
			}else {
				System.out.println("Not eligible for Vote");
			}
		}else {
			System.out.println("Enter Valid Age");
		}
		input.close();
	}

}
