package com.kodewala.streamapi3;

public class FindFirstNonRepeatingCharacter2 {

	// Task: find first non-repeating character using stream API
	public static void main(String[] args) {

		String str = "swiss";

		// using stream API
		Character output = str.chars() // Converts String into IntStream (integer values of characters)
				              .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
				              .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
				              .findFirst() // Returns the first non-repeating character as Optional<Character>
				              .get(); // Extracts the Character value from Optional

		System.out.println(output); // Prints first non-repeating character (w)
	}

}
