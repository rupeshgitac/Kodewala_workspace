package com.kodewala.streamapi3;

public class Driver2 {

	// Task: find first non repeating character  
	public static void main(String[] args) {

		// String name = "swiss";

		String name = "hellohi";

		char[] arr = name.toCharArray();

		// 1.using for loop (without stream API)
		for (int index = 0; index < arr.length; index++) {

			if (name.indexOf(arr[index]) == name.lastIndexOf(arr[index])) {

				System.out.println(arr[index]);

				break;
			}

		}
	}
}
