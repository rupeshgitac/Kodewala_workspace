package com.kodewala.collectons1;

import java.util.ArrayList;

public class ArrayListExp2 {

	public static void main(String[] args) {

		ArrayList<String> names = new ArrayList<String>();

		names.add("Gautam");
		names.add("Rohit");
		names.add("Smith");
		names.add("Vijay");
		names.add("Stalin");

		String name = names.get(0);

		System.out.println(name);
		
	}

}
