package com.kodewala.collectons4;

import java.util.ArrayList;

public class Driver {

	public static void main(String[] args) {

		// creating a container(Box) so that i can store String objects
		
		ArrayList<String> cities = new ArrayList<String>(); // Default capacity : 10

		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hyd");
		cities.add("Chennai");
		cities.add("Ahemadabad");
		cities.add("Delhi");
		cities.add("Mumbai");

		System.out.println(cities);
		
		cities.remove(3); // removing an element from 3rd index
		                  // As we know that ArrayList uses continuous memory location that's why 4th element will move to 3rd index, 5th element will move to 4th index and 6th element move to 5th index
		
		System.out.println(cities); // removing an element from 2nd index

	}

}
