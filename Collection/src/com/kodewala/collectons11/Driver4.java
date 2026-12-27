package com.kodewala.collectons11;

import java.util.Set;
import java.util.TreeSet;

public class Driver4 {  // TreeSet

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>(); // Time Complexity is always --> O(log n)

		
		set.add("Bangalore");                 
		set.add("Chennai");  // compareTo() method --> return type --> int
		                    // -ve --> first one is smaller
		                   //  +ve --> first one is large
		                   // zero --> same
		set.add("Amritsar");
		set.add("Bangalore");

		System.out.println(set);
	}
}


