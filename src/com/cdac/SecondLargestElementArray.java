package com.cdac;

public class SecondLargestElementArray {
	
	public static void main(String[] args) {
        int[] arr = {10, 40, 20, 50, 30};

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        boolean found = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[0]) {
                System.out.println(arr[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No second largest element");
        }
    }

}
