package com.kodewala.collectons14;
// Driver  and Product
import java.util.Set;
import java.util.TreeSet;

// sorting(Tree) + uniqueness(Set) --> TreeSet
public class Driver {

	public static void main(String[] args) {

		Product p1 = new Product("iphone18", "electronic");
		Product p2 = new Product("iphone18", "electronic");
		Product p3 = new Product("iphone18", "electronic");
		Product p4 = new Product("samsungs20", "electronic");
		Product p5 = new Product("lg23", "electronic");
		Product p6 = new Product("zylo", "electronic");


		Set<Product> products = new TreeSet<Product>();

		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);

		//System.out.println(products);

		for (Product p : products) {

			System.out.println(p.productName + ", " + p.productType);
		}
	}

}
