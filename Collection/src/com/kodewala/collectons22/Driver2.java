package com.kodewala.collectons22;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Task : Find the city name which starts with 'M'
public class Driver2 {

	public static void main(String[] args) {

		// There are two things here(collection will store the data and process the data) --> 1. Storage and 2. processing --> business logic

		// 1. Storage(Collection will store the data)
		List<String> list = new ArrayList<String>();

		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("Mumbai");
		list.add("Mysore");

		// 2. processing --> business logic

		// For-Each loop
		for (String city : list) {

			if (city.startsWith("M")) {

				System.out.println(city);
			}
		}
		
		// second way to Find the city name which starts with 'M'
		
		// java 8 onwards --> Stream API
		Stream<String> stream = list.stream(); // converting collection to stream
		
		// Transformed all the element to lower case
		Stream<String> transformedStream = stream.map(city->city.toLowerCase());
		
		// finding the city start with 'm'
		
		Stream<String> filteredstream = transformedStream.filter(c -> c.startsWith("m"));
		
		List<String> result = filteredstream.collect(Collectors.toList());
		
		System.out.println(result);
	}

}
