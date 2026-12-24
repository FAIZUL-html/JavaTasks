
package com.DSA;

import java.util.Arrays;

public class DuplicateElements {

	static void DuplicateElements(int arr[]) {

		Arrays.sort(arr);

		int start = 0;
		int lt = 1;

		while (lt < arr.length) {

			if (arr[start] == arr[lt]) {
				System.out.println(arr[start]);
				start++;
				lt++;
			} else {
				start = lt;
				lt++;
			}
		}
	}

	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 20, 40, 10, 50 };

		DuplicateElements(arr);
	}
}
