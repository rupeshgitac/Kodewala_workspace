package com.kodewala.collectons13;

import java.util.Set;
import java.util.TreeSet;

public class Driver { // TreeSet

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>();

		set.add("Bangalore");
		set.add("mumbai");
		set.add("Mysore");
		set.add("DElhi");
		set.add("Bangalore");
		set.add("Ddn"); // Dehradun
		set.add("Mysore");

		System.out.println(set);
		//System.out.println("mumbai".compareTo("Bangalore")); // +43
		//System.out.println("Bangalore".compareTo("mumbai")); // -43
		System.out.println("Mysore".compareTo("Mysore")); // 0 -->zero means elements are duplicate --> skip

	}

}
