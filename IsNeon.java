package com.problems;

public class IsNeon {
	
	public static void main(String[] args) {
		int num =99;
		int sum =0;
		int temp = num;
		
		while (temp > 0) {
			sum = sum + temp;
			temp = temp / 10;
		}
		
		if (sum == num) {
			System.out.println("is neon");
		}else {
			System.out.println("is not neon");
		}
	}

}
