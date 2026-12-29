package com.kodewala.streamapi3;

public class FindFirstNonRepeatingCharacter {

	// Task: find first non repeating character
	public static void main(String[] args) {

		String str = "swiss";

		char[] charArray = str.toCharArray(); // Converts String into character array and stores it in charArray(reference variable).

		// 1.using for loop (without stream API)
		for (int index = 0; index < charArray.length; index++) { // Iterates through each character in the array

			if (str.indexOf(charArray[index]) == str.lastIndexOf(charArray[index])) {  // Checks whether the character appears only once in the String

				System.out.println(charArray[index]); // Prints first non-repeating character (w)

				break; // Stops the loop after finding the first non-repeating character
			}
		}
		
	}

}
