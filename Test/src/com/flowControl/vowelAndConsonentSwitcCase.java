package com.flowControl;

import java.util.Scanner;

public class vowelAndConsonentSwitcCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a character: ");
		char ch = input.next().charAt(0);
		
		if(ch >= 65 && ch <= 90 || ch >= 97 && ch <= 122) {
			switch (ch) {
			case 'a':
				System.out.println("Vowel");
				break;
			case 'e':
				System.out.println("Vowel");
				break;
			case 'i':
				System.out.println("Vowel");
				break;
			case 'o':
				System.out.println("Vowel");
				break;
			case 'u':
				System.out.println("Vowel");
				break;
			case 'A':
				System.out.println("Vowel");
				break;
			case 'E':
				System.out.println("Vowel");
				break;
			case 'I':
				System.out.println("Vowel");
				break;
			case 'O':
				System.out.println("Vowel");
				break;
			case 'U':
				System.out.println("Vowel");
				break;
			default:
				System.out.println("Consonant");
				break;
			}
		}else {
			System.out.println("Enter the Valid Alpthbhat");
		}
		input.close();
	}

}
