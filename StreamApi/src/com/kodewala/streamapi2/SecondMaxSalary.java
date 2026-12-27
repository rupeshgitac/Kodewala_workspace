package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class SecondMaxSalary {

	public static void main(String[] args) {
		// Task: find second maximum salary from list using limit().
		List<Integer> salaries = Arrays.asList(
				 25000, 30000, 35000, 40000, 45000,
				 28000, 32000, 38000, 40000, 48000,
				 22000, 27000, 33000, 65000, 50000,
				 26000, 72000, 36000, 44000, 55000,
				 25000, 78000, 22000, 44000,55000
				);
		
		int secondMaxSalary = salaries.stream() // Converts List collection into Stream
				                      .distinct()  // Removes duplicate salaries
				                      .sorted((a,b) -> b.compareTo(a)) // Sorts salaries in descending order
				                      .limit(2)  // Takes the top 2 salaries: 78000, 72000
				                      .skip(1) // Skips the first salary: 78000
				                      .findFirst() // Gets the first remaining salary: 72000
				                      .get();  // Extracts the actual Integer value
		
		System.out.println("Second max salary: " + secondMaxSalary);

	}

}
