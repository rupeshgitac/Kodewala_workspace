package com.kodewala.collectons11;

import java.util.Set;
import java.util.TreeSet;

public class Driver3 {

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>(); // Time Complexity is always --> O(log n)

//		set.add("BLR");  // compareTo() method is called
//		set.add("A");    // What is return type of compareTo() method --> int

//		set.add("Bangalore");
//		set.add("Baa");

//		set.add("Baa");
//		set.add("Bangalore");
		
		set.add("Bangalore");                 
		set.add("Baa");  // compareTo() method is called here. --> [new element.compareTo().existing element]--> "Baa".compareTo()."Bangalore" --> new element("Baa") is considered as first String and existing element("Bangalore") is considered as second String 
		                 // What is return type of compareTo() method --> int

		System.out.println(set);
	}
}
