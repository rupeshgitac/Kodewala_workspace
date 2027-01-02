package com.kodewala.streamapi5;

public class FindNthNonRepeatingCharacter {
	
	public static void main(String[] args) {

	   String str = "communication";
		
	   // Task 1: Find the first non-repeating character from the given String using Stream API.
	   
	   Character output1 = str.chars() // Converts String into IntStream (integer values of characters)
						      .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
						      .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
						      .findFirst() // Returns the first non-repeating character as Optional<Character>
						      .get(); // Extracts the Character value from Optional
	 
	   System.out.println("First non-repeating character: " + output1); // Prints first non-repeating character (u)

	   // Task 2: Find the second non-repeating character from the given String using Stream API.
	   
	   Character output2 = str.chars() // Converts String into IntStream (integer values of characters)
				              .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
				              .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
				              .skip(1) // Skips the first non-repeating character
				              .findFirst() // Returns the first non-repeating character as Optional<Character>
				              .get(); // Extracts the Character value from Optional

	   System.out.println("Second non-repeating character: " + output2); // Prints second non-repeating character (a)
		
		
	   // Task 3: Find the third non-repeating character from the given String using Stream API.
		
	   Character output3 = str.chars() // Converts String into IntStream (integer values of characters)
	                          .mapToObj(c -> (char) c) // Converts each integer value into Character object (Stream<Character>)
	                          .filter(c -> str.indexOf(c) == str.lastIndexOf(c)) // Filters non-repeating characters (first occurrence = last occurrence)
	                          .skip(2) // Skips the first two non-repeating characters
	                          .findFirst() // Returns the first non-repeating character as Optional<Character>
	                          .get(); // Extracts the Character value from Optional
		
	  System.out.println("Third non-repeating character: " + output3); // Prints third non-repeating character (t)

	}

}
