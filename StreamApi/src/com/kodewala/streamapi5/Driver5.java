package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver5 {

	public static void main(String[] args) {

		// Task: Divide the list into two parts:
		// 1. Cities starting with the letter 'M'
		// 2. Remaining cities
		
		List<String> cities = Arrays.asList("Bangalore", "Mumbai", "Hyderabad", "Chennai", "Madurai", "Delhi", "Pune",
				"Kolkata", "Mysore", "Ahmedabad", "Jaipur", "Lucknow", "Mangalore", "Bhopal", "Indore", "Nagpur",
				"Meerut", "Surat", "Vadodara", "Rajkot", "Coimbatore", "Kochi", "Moradabad", "Thiruvananthapuram",
				"Visakhapatnam", "Vijayawada", "Guntur", "Warangal", "Nashik", "Aurangabad", "Solapur", "Kolhapur",
				"Amritsar", "Ludhiana", "Jalandhar", "Chandigarh", "Dehradun", "Haridwar", "Ranchi", "Patna",
				"Muzaffarpur", "Guwahati", "Shillong", "Agra", "Varanasi", "Mathura", "Prayagraj", "Kanpur", "Jodhpur",
				"Udaipur");
		
		Map<Boolean, List<String>> result = cities.stream().collect(Collectors.partitioningBy(w -> w.startsWith("M")));
		
		System.out.println(result);

	}

}
