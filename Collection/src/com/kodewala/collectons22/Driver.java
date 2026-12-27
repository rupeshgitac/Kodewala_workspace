package com.kodewala.collectons22;
// Stream API --> 22.12.26
import java.util.ArrayList;
import java.util.List;

// Task : Find the city name which starts with 'M' 

public class Driver {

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
	}

}
