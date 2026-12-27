package com.kodewala.collectons10;

import java.util.HashSet;

import com.kodewala.collectons9.Customer;

public class Driver {

	public static void main(String[] args) {
		
		Customer c1 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		Customer c2 = new Customer("Ali", "Mo", "mo@kw.com");
		Customer c3 = new Customer("Shubham", "Sharma", "ss@kw.com");
		Customer c4 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		Customer c5 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		Customer c6 = new Customer("Ali", "Mo", "mo@kw.com");
		Customer c7 = new Customer("Shubham", "Sharma", "ss@kw.com");
		Customer c8 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		Customer c9 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		
		//System.out.println(c1.equals(c4) + " "+c1.hashCode() +" "+c4.hashCode()); // false [Customer class does not override the equals() method] ==>[if you will override the equals() method in Customer class then it will compare the content rather than references,now result will be true]
		
		// Store customers
		HashSet<Customer> customers = new HashSet<Customer>(64);

		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		customers.add(c4);
		customers.add(c5);
		customers.add(c6);
		customers.add(c7);
		customers.add(c8);
		customers.add(c9);
		System.out.println(customers.size());
	}

}
