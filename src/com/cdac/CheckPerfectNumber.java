package com.cdac;

public class CheckPerfectNumber {
	
	 public static void main(String[] args) {
	        int n = 28;
	        int sum = 0;

	        for (int i = 1; i < n; i++) {
	            if (n % i == 0) {
	                sum = sum + i;
	            }
	        }

	        if (n > 0 && sum == n) {
	            System.out.println("Perfect Number");
	        } else {
	            System.out.println("Not Perfect Number");
	        }
	 }
}
	


