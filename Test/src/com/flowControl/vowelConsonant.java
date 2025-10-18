package com.flowControl;

import java.util.Scanner;

public class vowelConsonant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a Character: ");
		//For Character Input
		char ch = input.next().charAt(0);
		
		//For Lower and Upper Case Character
		if(ch >= 65 && ch <= 90 || ch >= 97 && ch <= 122) {
			//For Vowel (Lower case)
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				System.out.println("Vowel");
			//For Vowel (Upper case)
			}else if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
				System.out.println("Vowel");
			}else {
				System.out.println("Consonant");
			}
		}else {
			System.out.println("Invalid Character");
		}
		input.close();
	}

}
