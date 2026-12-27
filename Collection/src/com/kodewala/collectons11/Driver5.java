package com.kodewala.collectons11;

import java.util.Set;
import java.util.TreeSet;

public class Driver5 {  // TreeSet

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>(); // Time Complexity is always --> O(log n)

		
		set.add("Apple");
		set.add("Banana");
		set.add("Mango");
		set.add("apple");
		set.add("Apple");

		System.out.println(set);
	}
}
