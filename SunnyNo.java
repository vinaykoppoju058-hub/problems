package com.problems;

public class SunnyNo {

	public static void main(String[] args) {
		int num = 8;
		
		
		int value = num + 1;
		int sqrt=(int) Math.sqrt(value);
		
		if (sqrt * sqrt == value) {
			System.out.println(num+": "+"Sunny number");
		}else {
			System.out.println(num+" :"
					+ ""+ "! sunny number");
		}
	}

}
