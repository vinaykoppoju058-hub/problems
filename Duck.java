package com.problems;

public class Duck {

	public static void main(String[] args) {
		int num = 1023;
		int temp = num;
		boolean isduck = false;
		
		while (num > 0) {
			int digit = num % 10;
			
			if (digit == 0) {
				isduck = true;
			}
			num = num /10;
		}
		if (isduck ) {
			System.out.println(temp +"Is a Duck number");
		}else {
			System.out.println(temp +"! a duck number");
		}
	}

}
