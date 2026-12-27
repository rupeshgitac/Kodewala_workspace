package com.kodewala.collectons1;

import java.util.ArrayList;

public class ArrayListExp {

	public static void main(String[] args) {

		// create a container which will hold something(object)

		ArrayList<String> learners = new ArrayList<String>();
		// Storing the data
		learners.add("Gautam");
		learners.add("Prince");
		learners.add("Aman");
		learners.add("Rohit");
		learners.add("Gautam");
		learners.add("Aman");
		learners.add(null);
		learners.add(null);

		// read the data from Container/ArrayList
		System.out.println(learners);
	}

}
