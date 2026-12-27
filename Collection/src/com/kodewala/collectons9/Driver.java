package com.kodewala.collectons9;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {

		String name1 = "Vaidik";
		String name2 = "Vaidik";
		System.out.println(name1.equals(name2)); // true[because by default String class overridden the equals() method thats's why it will compare the contents not the references]
		
		Customer c1 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		Customer c2 = new Customer("Ali", "Mo", "mo@kw.com");
		Customer c3 = new Customer("Shubham", "Sharma", "ss@kw.com");
		Customer c4 = new Customer("Vaidik", "Namdev", "vn@kw.com");

		System.out.println(c1.equals(c4) + " "+c1.hashCode() +" "+c4.hashCode()); // false [Customer class does not override the equals() method] ==>[if you will override the equals() method in Customer class then it will compare the content rather than references,now result will be true] 
		// Store customers
		HashSet<Customer> customers = new HashSet<Customer>();

		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		customers.add(c4);
		System.out.println(customers.size());
	}
}
