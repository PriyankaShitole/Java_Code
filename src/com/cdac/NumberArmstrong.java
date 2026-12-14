package com.cdac;

public class NumberArmstrong {
	
	public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int digits = 0;
        int sum = 0;

        do {
            digits++;
            temp = temp / 10;
        } while (temp != 0);

        temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;

            for (int i = 0; i < digits; i++) {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }

}
