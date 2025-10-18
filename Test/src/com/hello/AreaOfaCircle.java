package com.hello;

import java.util.Scanner;

public class AreaOfaCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		double pi = 3.14159265359;
		System.out.println("Enter Radius: ");
		int radius = input.nextInt();
		System.out.println("Area of a circle: " + (pi*(radius*radius)));
		input.close();
	}

}
