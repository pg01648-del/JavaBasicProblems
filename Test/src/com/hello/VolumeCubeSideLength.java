package com.hello;

import java.util.Scanner;

public class VolumeCubeSideLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter Numner: ");
		int num = input.nextInt();
		System.out.println("Volume of a cube using side length: " + (num*num*num));
		
		input.close();
	}

}
