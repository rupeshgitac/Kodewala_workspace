package com.kodewala.streamapi4;

import java.util.Arrays;
import java.util.List;

public class Driver1 {

	
	public static void main(String[] args) {
		
		List<String> input = Arrays.asList("Hyderabad","Mumbai","Bangalore","Chennai","Mysore","Goa","Ahmedabad","Raipur","Jaipur","GGN");
		
		// Task: Convert all the character to upper case
		
		//input.stream().map(c -> c.toUpperCase()).forEach(city -> System.out.println(city +", exwcuted by - "+ Thread.currentThread().getName()));  // stream()[called sequential stream or normal stream]--> it uses single thread called main thread to execute --> it is slow 
		
		input.parallelStream().map(c -> c.toUpperCase()).forEach(city -> System.out.println(city +", exwcuted by - "+ Thread.currentThread().getName())); // parallelStream() --> it uses multiple to execute --> it is fast

	}

}
