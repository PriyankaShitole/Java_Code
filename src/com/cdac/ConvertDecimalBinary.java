package com.cdac;

public class ConvertDecimalBinary {
	
	 public static void main(String[] args) {
	        int n = 10;
	        String binary = "";

	        do {
	            int remainder = n % 2;
	            binary = remainder + binary;
	            n = n / 2;
	        } while (n > 0);

	        System.out.println(binary);
	    }

}
