package com.kodewala.collectons4;

import java.util.ArrayList;

public class Driver2 {

	public static void main(String[] args) {

		 int amount = 100; // during execution we are able to change the value of amount while performing debug
		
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
		
		cities.add(3,"Gurgaon"); // adding an element to 3rd index
		
		System.out.println(cities); 
		
		//cities.get(2); // it directly goes to the address and get the element.
		               // it will not scan all the elements
		
		System.out.println(cities.get(2)); // it directly goes to the address and get the element.
                                           // it will not scan all the elements
		
//		System.out.println(amount);
	}

}
