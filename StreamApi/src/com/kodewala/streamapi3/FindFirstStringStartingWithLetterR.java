package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstStringStartingWithLetterR {

	// Task: find the first String starting with 'R'
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Mohan","Ajit","Ramesh","Ajay","Raj","Manoj","Rahul");
		
		Optional<String> filteredList = names.stream() // Converts Collection (List) into Stream
				                             .filter(name -> name.startsWith("R")) // Filters and keeps only Strings starting with uppercase 'R'
				                             .findFirst(); // Returns the first matching String as Optional<String>
		 
		System.out.println(filteredList.get()); // Extracts the actual String value from Optional<String> and prints it
				                       
	}

}
