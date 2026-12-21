package com.DSA;

public class MissingNumber_2 {
	static int  MissingNumber_2(int arr[] ,int start, int last) {
		int expectedsum = (last*(last+1)/2)-((start-1)*start/2);
		int actualsum = 0;
		for(int i = 0; i<arr.length; i++) {
			actualsum += arr[i];
		}
		int final1 = expectedsum-actualsum;
		return final1;
		
	}

	public static void main(String[] args) {
		int arr[] = { 10, 11, 13, 14, 15 };
		int start = arr[0];
		int last = arr[arr.length - 1];
		int result = MissingNumber_2(arr, start, last);
		System.out.println(result);

	}
}
