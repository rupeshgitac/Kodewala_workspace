package com.kodewala.streamapi3;

public class FindSecondNonRepeatingChar {

	// Task-1: find second non-repeating character using stream API
	public static void main(String[] args) {

		String str = "programming";

		// using stream API
		Character output1 = str.chars() // Converts String into IntStream (integer values of characters)
				              .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
				              .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
				              .skip(1) // Skips the first non-repeating character
				              .findFirst() // Returns the first non-repeating character as Optional<Character>
				              .get(); // Extracts the Character value from Optional

		System.out.println(output1); // Prints second non-repeating character (o)
		
		
		// Task-2: find third non-repeating character using stream API
		
		Character output2 = str.chars() // Converts String into IntStream (integer values of characters)
	              .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
	              .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
	              .skip(2) // Skips the second non-repeating character
	              .findFirst() // Returns the first non-repeating character as Optional<Character>
	              .get(); // Extracts the Character value from Optional
		
		System.out.println(output2); // Prints third non-repeating character (a)

	}

}
