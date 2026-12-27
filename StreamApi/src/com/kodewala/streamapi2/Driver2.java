package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) {
		
		List<String> input = Arrays.asList("Bangalore","Chennai","Hyderabad","Mumbai","Pune","Hyderabad","Mumbai","Mysore","Goa");
		
		// Task 1: remove the duplicate elements
		System.out.println("====remove duplicate elements====");
		input.stream().distinct().forEach(w -> System.out.println(w));

		// Task 2: take only first 3 element
		System.out.println("====take only first 3 elements====");
		input.stream().limit(3).forEach(w -> System.out.println(w));
		
		// Task 3: do not take first N element. here N = 2
		System.out.println("====don't take first 2 elements====");
		input.stream().skip(2).forEach(w -> System.out.println(w));
		
		// Task 4: sort the elements --> ascending order (natural order)
		System.out.println("====sorted elements(natural order)====");
		input.stream().sorted().forEach(w -> System.out.println(w));
		
		// Task 4: sort by length
		System.out.println("====sorted by length====");
		input.stream().sorted((a,b) -> b.length() - a.length()).forEach(w -> System.out.println(w));
	}

}
