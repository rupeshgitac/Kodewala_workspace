package com.kodewala.collectons6;

// Set --> 01.12.26
// Set stores unique elements(not duplicate) and does not maintain insertion order
import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {

		String element = "BLR";
		int hash = element.hashCode();
		System.out.println(hash);
		
		// bitwise AND operator hash & (N-1)--> hash & 15 --> 65864 & 15 --> 0 to 15 --> 4th
		
		int spreadHash = hash^(hash>>>16);
		
		int index = spreadHash & 15; // --> 15 = capacity-1 = 16-1
		System.out.println(index);

		// default capacity : 16 (index 0 to 15)
		// load factor = 0.75, Threshold: 16 × 0.75 = 12 . if you cross 12 element(adding 13th element) capacity will be doubled --> 16*2 = 32
		HashSet<String> set = new HashSet<String>();

		set.add("BLR");
		set.add("CH");
		set.add("DL");
		set.add("BLR");
		set.add("AHM");
		set.add("CG");

		System.out.println(set);

	}

}
