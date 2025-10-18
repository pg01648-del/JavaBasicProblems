package com.flowControl;

import java.util.Scanner;

public class compareTwoString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter first string: ");
		String str1 = input.nextLine();
		System.out.println("Enter second string: ");
		String str2 = input.nextLine();
		
		if(str1.length() == str2.length()) {
			System.out.println("Both strings lenght are equal");
		}else {
			System.out.println("Both strings length are not equal");
		}
		input.close();
	}

}
