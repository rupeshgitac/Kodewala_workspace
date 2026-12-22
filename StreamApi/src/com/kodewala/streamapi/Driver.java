package com.kodewala.streamapi;

//Stream API --> 22.12.26
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) {

		List<String> cities = Arrays.asList("Bangalore", "Mumbai", "Hyderabad", "Ahemdabad", "Mysore", "Chennai","Goa");
		
		// Task --> find out the city name whose length is more than 7
		
		// intermediate operation : stream.map(logic)-->stream --> filter(logic) --> stream -->sort(logic) --> stream
		List<String> output = cities.stream().filter(city -> city.length()>7).collect(Collectors.toList());
		
		System.out.println(output);
	}
}
