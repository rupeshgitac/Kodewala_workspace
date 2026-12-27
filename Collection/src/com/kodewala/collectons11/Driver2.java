package com.kodewala.collectons11;

import java.util.Set;
import java.util.TreeSet;

public class Driver2 {

	public static void main(String[] args) {
		
		// if our requirement is to sort the element --> use TreeSet --> unique + Sorting(Ascending order(natural order) by default)
		Set<String> set = new TreeSet<String>();

		set.add("XYZ");
		set.add("BLR");
		set.add("Delhi");
		set.add("GGN");
		set.add("AHM");
		set.add("HYD");
		set.add("CH");
		set.add("HYD");
		set.add("CH");
		//set.add(null);  // Note --> TreeSet doesn't allow null.

		System.out.println(set);
	}
}
