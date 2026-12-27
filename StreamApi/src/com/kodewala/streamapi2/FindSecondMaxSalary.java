package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class FindSecondMaxSalary {

	public static void main(String[] args) {

		// Task: find second maximum salary from list
		List<Integer> salaries = Arrays.asList
				(25000, 30000, 35000, 40000, 45000,
				 28000, 32000, 38000, 40000, 48000,
				 22000, 27000, 33000, 65000, 50000,
				 26000, 72000, 36000, 44000, 55000,
				 25000, 78000, 22000, 44000,55000
				);

		int secondMaxSalary = salaries.stream()  // Converts List collection into Stream
				                      .distinct()  // Intermediate operation: Removes duplicate salaries
				                      .sorted((a,b) -> b.compareTo(a)) // Intermediate operation: Sorts salaries in descending order --> Highest salary comes first
				                      .skip(1) // Intermediate operation: Skips the first element (highest salary)
				                      .findFirst() // Terminal operation: Returns the first remaining element --> // Return type is Optional<Integer>
				                      .get();   // Extracts the actual Integer value from Optional
		
		System.out.println("Second max salary: " + secondMaxSalary);
		
		// Note --> If you want to 3rd max salary then you need to write --> skip(2) instead of skip(1)
		// for nth max salary --> skip((n-1))
		
		int thirdMaxSalary = salaries.stream()  // Converts List collection into Stream
				                     .distinct()  // Intermediate operation: Removes duplicate salaries
				                     .sorted((a,b) -> b.compareTo(a)) // Intermediate operation: Sorts salaries in descending order --> Highest salary comes first
				                     .skip(2) // Intermediate operation: Skips the second element (highest salary)
				                     .findFirst() // Terminal operation: Returns the first remaining element --> // Return type is Optional<Integer>
				                     .get();   // Extracts the actual Integer value from Optional
		  
		System.out.println("Third max salary: " + thirdMaxSalary);
	}

}
