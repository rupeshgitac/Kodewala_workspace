package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class FindStringStartingWithLetterM {

	// Task: Check some String name starting with 'M' or not
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Mohan","Ajit","Ramesh","Ajay","Raj","Manoj","Rahul","Manjit");
		
		boolean result = names.stream().anyMatch(name -> name.startsWith("M"));
		
		System.out.println(result); // true

	}

}
