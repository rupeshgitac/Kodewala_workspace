package com.kodewala.streamapi.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortingNumbers {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(3,7,6,14,21,10, 15, 20, 25, 30, 35, 40, 45);

		List<Integer> sortedNumbers = list.stream().sorted().collect(Collectors.toList());
		
		System.out.println(sortedNumbers); // sorting in ascending order(natural order)

	}

}
