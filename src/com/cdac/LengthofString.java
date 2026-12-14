package com.cdac;

public class LengthofString {
	
	public static void main(String[] args) {
        String str = "Hello World";
        int count = 0;

        for (char ch : str.toCharArray()) {
            count++;
        }

        System.out.println(count);
    }

}
