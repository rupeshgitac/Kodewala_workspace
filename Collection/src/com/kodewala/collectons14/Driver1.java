package com.kodewala.collectons14;

import java.util.Set;
import java.util.TreeSet;

// sorting(Tree) + uniqueness(Set) --> TreeSet
public class Driver1 {

	public static void main(String[] args) {

		Product1 p1 = new Product1("iphone18", "electronic");
		Product1 p2 = new Product1("iphone18", "aelectronic");
		Product1 p3 = new Product1("iphone18", "electronic");
		Product1 p4 = new Product1("samsungs20", "electronic");
		Product1 p5 = new Product1("lg23", "electronic");
		Product1 p6 = new Product1("zylo", "electronic");


		Set<Product1> products = new TreeSet<Product1>();

		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);

		//System.out.println(products);

		for (Product1 pd : products) {

			System.out.println(pd.productName + ", " + pd.productType);
		}
	}

}
