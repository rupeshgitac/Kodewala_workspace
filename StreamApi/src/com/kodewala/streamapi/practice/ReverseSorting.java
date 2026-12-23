package com.kodewala.streamapi.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseSorting {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(3,7,6,14,21,10, 15, 20, 25, 30, 35, 40, 45);

		List<Integer> reverseSortedNumbers = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		System.out.println(reverseSortedNumbers); // sorting in ascending order(natural order)

	}

}
