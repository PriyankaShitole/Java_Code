package com.cdac;


public class Palindrome {
    public static void main(String[] args) {

        String str = "MOM";
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }
        
        System.out.println("Original String: " +str);
        System.out.println("Reverse String: " +reverse);
        
        if(str.equals(reverse)) {
        	
        	System.out.println("palindrome");
        	
        }
        else {
        	System.out.println("Not Palindrome");
        }

      
    }
}
