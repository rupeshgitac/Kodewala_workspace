package com.kodewala.collectons11;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) {
		
		// if our requirement is to store unique element and maintain insertion order then we need to use LinkedHashSet. --> LinkedList + HashSet = LinkedHashSet
		// if our requirement is to sort the element --> use TreeSet --> see Driver2 class
		Set<String> set = new LinkedHashSet<String>();

		set.add("BLR");
		set.add("Delhi");
		set.add("GGN");
		set.add("AHM");
		set.add("HYD");
		set.add("CH");
		set.add("HYD");
		set.add("CH");
		
		System.out.println(set);
	}
}
