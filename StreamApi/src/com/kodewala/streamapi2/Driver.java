package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) {
		
		// Task: find out city name starting with 'B' --> flatMap() --> it convert 2D array to 1D array
		                                                // Note: map() is applied on 1D array and flatMap() is applied on 2D array
		List<List<String>> data = Arrays.asList(
			    Arrays.asList("Bangalore", "Karnataka", "Mysore"),
			    Arrays.asList("Chennai","Bhopal", "Tamil Nadu", "Delhi"),
			    Arrays.asList("Hyderabad", "Telangana", "Goa"),
			    Arrays.asList("Mumbai", "Maharashtra", "Pune")
			);
		
		System.out.println("input: " + data);
		
		// First convert 2D array/list to 1D --> flatMap() will convert 2D to 1D
		System.out.println(data.stream().flatMap(list -> list.stream()).collect(Collectors.toList())); // converted 2D to 1D
		
		//data.stream().flatMap(list -> list.stream()).filter(w -> w.startsWith("B")).forEach(w -> System.out.println(w));  // print by using forEach()
		
		System.out.println(data.stream().flatMap(list -> list.stream()).filter(w -> w.startsWith("B")).collect(Collectors.toList()));  // here you can print by using collect(Collectors.toList() 
	}

}
