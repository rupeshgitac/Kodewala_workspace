package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateFromList2 {

	public static void main(String[] args) {
		
		// Task: find duplicate from the list using stream API --> most important question for interview
		List<String> cities = Arrays.asList("Bangalore","Chennai","Bangalore","Hyderabad","Chandigarh","Bangalore","Mysore","Hyderabad","Gurugram");

		Set<String> set = new HashSet<>(); // does not allow duplicate
		
		List<String> duplicates	 = cities.stream() // Converts the List collection into a Stream object
				                         .filter(city -> !set.add(city)) // Filters and selects only duplicate cities
	                                     .distinct()  // Removes repeated duplicate cities
				                         .collect(Collectors.toList()); // Collects the final result into a List
		
		System.out.println(duplicates);
		
		
	}

}
