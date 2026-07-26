package com.problems;

public class SpyNumber {

	public static void main(String[] args) {
		int num = 123;
		int temp = num;
		
		int sum =0;
		int product=1;
		
		while (num > 0) {
			
			int digit = num % 10;
			
			sum =  sum + digit;
			product = product * digit;
			num = num /10;
		}
	if (sum == product) {
		System.out.println(temp+" "+"Spy number");
	}else {
		System.out.println(temp+" "+"! spy number");
	}
	}

}
