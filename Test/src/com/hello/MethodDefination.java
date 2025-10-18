package com.hello;

public class MethodDefination {
	
	public int add(int a, int b) {
		return a+b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodDefination obj = new MethodDefination();
		int sum = obj.add(5,7);
		
		int sum2 = obj.add(15,7);
		
		System.out.println("sum of a and b: " + sum);
		System.out.println("sum of a and b: " + sum2);
	}

}
