package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver3 {

	public static void main(String[] args) {
		
		// Interview Question--> What happens if you call terminal operation twice on same stream.
	   // Answer --> It will give the exception called IllegalStateException.
		
		List<Integer> input = Arrays.asList(2,3,4,6,8,4,1,6,4,3);
		
		Stream<Integer> stream = input.stream(); // stream
		
		List<Integer> output = stream.filter(n -> n % 2 == 0).map(n -> n *5).collect(Collectors.toList());
		
		System.out.println(output); // [10, 20, 30, 40, 20, 30, 20]

		// if you don't want IllegalStateException then you need to create another(different) stream.
		Stream<Integer> stream1 = input.stream();
		
		stream1.filter(n -> n % 2 == 0).map(n -> n *5).forEach(n -> System.out.println(n)); // IllegalStateException
		
		long total = input.stream().filter(n -> n % 2 == 0).map(n -> n *5).count();
		
		System.out.println("Total length: "+ total);

	}

}
