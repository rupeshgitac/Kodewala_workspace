package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class FindSecondLowestSalary {

	public static void main(String[] args) {
		
		List<Integer> salaries = Arrays.asList(25000,50000,45000,30000,35000,20000,30000,45000);

		int secondLowestSalary = salaries.stream() // Converts List collection into
				                         .distinct() // Intermediate operation: Removes duplicate salaries
				                         .sorted() // Intermediate operation: Sorts salaries in ascending order (lowest to highest)
				                         .skip(1) // Intermediate operation: Skips the first element (lowest salary)
				                         .findFirst() // Terminal operation: Returns the first remaining element --> // Return type is Optional<Integer>
				                         .get(); // Extracts the actual Integer value from Optional
		
		System.out.println("Second lowest salary: " + secondLowestSalary);
	}

}
