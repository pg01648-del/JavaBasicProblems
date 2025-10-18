package com.flowControl;

import java.util.Scanner;

public class gradeBasedOnMarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the marks: ");
		int marks = input.nextInt();
		
		if(marks >= 90 && marks <= 100) {
			System.out.println("AA");
		}else if(marks >= 70 && marks < 90) {
			System.out.println("A+");
		}else if(marks >= 60 && marks < 70) {
			System.out.println("A");
		}else if(marks >= 50 && marks < 60) {
			System.out.println("B");
		}else if(marks >= 35 && marks < 50) {
			System.out.println("C");
		}
		else if(marks >= 30 && marks < 35) {
			System.out.println("FAIL");
		}else {
			System.out.println("Enter the valid marks");
		}
		input.close();
	}

}
