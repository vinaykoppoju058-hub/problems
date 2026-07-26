package com.problems;

public class nean {

	public static void main(String[] args) {
		int num =9;
		int square= num*num;
		int sum =0;
		int temp = num;
		
		while (temp > 0) {
			int digits = temp % 10;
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
