package com.kodewala.collectons16;

//Iterable --> Iterator --> 15.12.26
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {

	public static void main(String[] args) {

		List<String> products = new ArrayList<String>();

		products.add("IPhone18");
		products.add("IPhone19");
		products.add("IPhone17");
		products.add("IPhone10");

		// What are the ways to iterate the collection ?
		// There are 3 ways to iterate the collection

		System.out.println("traditional for loop=====");
		// 1. for loop(traditional for loop)
		for (int index = 0; index < products.size(); index++) {
			System.out.println(products.get(index));
		}

		System.out.println("For-Each loop=====");

		// 2. For-Each loop
		for (String product : products) {
			System.out.println(product);
		}

		// 3. Using Iterator --> we can iterate any collection

		System.out.println("Using Iterator=====");
		Iterator<String> itr = products.iterator();
		while (itr.hasNext()) { // hasNext() checks if next element is available or not
			String product = itr.next();
			System.out.println(product);
		}
	}
}
