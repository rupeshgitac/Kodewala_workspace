package com.kodewala.streamapi.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenAndOddNumbers {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(3,7,6,14,21,10, 15, 20, 25, 30, 35, 40, 45);
		
		// Even numbers
		List<Integer> evenNumbers = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList()); // Even numbers
		
		System.out.println(evenNumbers);
		
		// Odd numbers
		List<Integer> oddNumbers = list.stream().filter(n -> n % 2 != 0).collect(Collectors.toList()); // Odd numbers
		
		System.out.println(oddNumbers);

		

	}

}
