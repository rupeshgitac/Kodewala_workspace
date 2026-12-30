package com.kodewala.streamapi3;

public class FindThirdNonRepeatingCharacter {

	// Task: find third non-repeating character using stream API
	public static void main(String[] args) {

		String str = "programming";

		// using stream API
		Character output = str.chars() // Converts String into IntStream (integer values of characters)
				              .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
				              .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
				              .skip(2) // Skips the second non-repeating character
				              .findFirst() // Returns the first non-repeating character as Optional<Character>
				              .get(); // Extracts the Character value from Optional

		System.out.println(output); // Prints third non-repeating character (a)
	}

}
