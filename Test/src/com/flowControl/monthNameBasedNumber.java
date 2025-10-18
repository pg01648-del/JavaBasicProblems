package com.flowControl;

import java.util.Scanner;

public class monthNameBasedNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter month name: ");
		String month = input.nextLine();
		
		month = month.toLowerCase();
		
		switch (month) {
		case "january":
			System.out.println("Month number: 1");
			break;

		case "febuary":
			System.out.println("Month number: 2");
			break;
		case "march":
			System.out.println("Month number: 3");
			break;
		case "april":
			System.out.println("Month number: 4");
			break;
		case "may":
			System.out.println("Month number: 5");
			break;
		case "june":
			System.out.println("Month number: 6");
			break;
		case "july":
			System.out.println("Month number: 7");
			break;
		case "august":
			System.out.println("Month number: 8");
			break;
		case "september":
			System.out.println("Month number: 9");
			break;
		case "october":
			System.out.println("Month number: 10");
			break;
		case "november":
			System.out.println("Month number: 11");
			break;
		case "december":
			System.out.println("Month number: 12");
			break;
		default:
			System.out.println("Enter valid month");
			break;
		}
		input.close();
	}

}
