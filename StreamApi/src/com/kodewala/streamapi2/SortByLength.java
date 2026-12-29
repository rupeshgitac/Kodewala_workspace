package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class SortByLength {

	public static void main(String[] args) {
		
		// Task: sort the element by length
		List<String> list = Arrays.asList("Bangalore","Chennai","Hyderabad","Mumbai","Pune","Hyderabad","Mumbai","Mysore","Goa");

		list.stream().sorted((a,b) -> b.length() - a.length()).forEach(w -> System.out.println(w));

	}

}
