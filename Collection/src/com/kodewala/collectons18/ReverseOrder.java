package com.kodewala.collectons18;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseOrder {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();

		numbers.add(50);
		numbers.add(10);
		numbers.add(40);
		numbers.add(20);
		numbers.add(30);

		System.out.println(numbers); // [50, 10, 40, 20, 30]
		
		Collections.reverse(numbers); // Simply reverses the existing order. It does not perform sorting.
		System.out.println(numbers); // [30, 20, 40, 10, 50]
		
		// sorting in ascending(natural) order
		Collections.sort(numbers);
		System.out.println(numbers); // [10, 20, 30, 40, 50]
		
		// reverse sorting (sorting in descending order)
		Collections.sort(numbers, Collections.reverseOrder()); // Sorts elements in descending order (largest to smallest).
		System.out.println(numbers); // [50, 40, 30, 20, 10]
		
	}

}
