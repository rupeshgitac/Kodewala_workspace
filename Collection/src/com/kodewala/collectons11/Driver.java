package com.kodewala.collectons11;
// 07.12.26
import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		
		// HashSet stores unique element(not duplicate) and does not maintain insertion order
		// if our requirement is to store unique element and maintain insertion order then we need to use LinkedHashSet --> see Driver1 class
		
		Set<String> set = new HashSet<String>();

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
