package com.kodewala.collectons11.Iterable;

import java.util.ArrayList;

public class Driver16 {

	public static void main(String[] args) {

		ArrayList<String> products = new ArrayList<String>();

		products.add("Iphone");
		products.add("Android");
		products.add("Macbook");
		products.add("Windows");

		// for loop(tradition for loop)

		for (int index = 0; index < products.size(); index++) {
			System.out.println(products.get(index));
		}

		System.out.println("for each loop=======");
		
		// for each loop
		for (String product : products) {
			System.out.println(product);
		}
	}

}
