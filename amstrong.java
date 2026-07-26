package com.problems;

public class amstrong {
	public static void main(String[] args) {
		        int num = 153;
		        int temp = num;
		        int count = 0;
		        System.out.println("number:"+num);
		        // Count digits
		        while (temp > 0) {
		            temp = temp / 10;
		            count++;
		        }
		        temp = num;
		        int sum = 0;
		        while (temp > 0) {
		            int rem = temp % 10;
		            int power = 1;
	            int i = 1;
	            while (i <= count) {
		                power = power * rem;
	                i++;
	            }
		            sum = sum + power;
		            temp = temp / 10;
		        }
		        if (sum == num)
		            System.out.println("Armstrong Number");
		        else
		            System.out.println("Not Armstrong Number");
		    }
		}
	
