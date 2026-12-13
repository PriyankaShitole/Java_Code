package com.cdac;

public class ReverseString {
//
	public static void main(String[] args) {
//	
//		String str = "priyanka";
//		String rev = " ";
//		
//		for(int i=str.length()-1; i>=0; i--) {
//			rev = rev+str.charAt(i);
//		}
//		System.out.println("original String : " +str);
//		System.out.println("Reverse string :" +rev);
//	}
//
//}
		String str = "priyanka";
		
		StringBuilder sb = new StringBuilder(str);
		
		System.out.println("Reverse String: "+sb.reverse());

	
	}
}