package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) {
		
		List<Integer> input = Arrays.asList(2,3,4,6,8,4,1,6,4,3);
		
		// Task : find out even numbers from given list of integers and then multiply by 5.
		// Also you can the number as well(total)/print
		
		List<Integer> output = input.stream().filter(n -> n % 2 == 0).map(n -> n *5).collect(Collectors.toList());
		
		System.out.println(output); // [10, 20, 30, 40, 20, 30, 20]

		// print by using forEach
		input.stream().filter(n -> n % 2 == 0).map(n -> n *5).forEach(n -> System.out.println(n));
		
		long total = input.stream().filter(n -> n % 2 == 0).map(n -> n *5).count();
		
		System.out.println("Total length: " + total);

	}
}

