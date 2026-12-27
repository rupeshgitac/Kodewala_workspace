package com.kodewala.collectons7;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

		// Set stores unique element (not duplicate)
		// it does not maintain insertion order
		// it allow one null(because multiple null cause of duplicate element and set does not store duplicate elements that's why Set will store one null)
		Set<String> set = new HashSet<String>();

		set.add("BLR");
		set.add("Delhi");
		set.add("Mumbai");
		set.add("Hyderabad");
		set.add("Ahmedabad");
		set.add("Mysore");
		set.add("Ahmedabad");

		System.out.println(set);
	}

}
