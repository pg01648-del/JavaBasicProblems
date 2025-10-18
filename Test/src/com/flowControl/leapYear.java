package com.flowControl;

import java.util.Scanner;

public class leapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the year: ");
		int year = input.nextInt();
		
		if(year % 4 == 0 && year % 100 != 0) {
			System.out.println(year + " is Leap Year");
		}else if(year % 400 == 0) {
			System.out.println(year + " is Leap Year");
		}else {
			System.out.println(year + " is not a Leap Year");
		}
	}

}
