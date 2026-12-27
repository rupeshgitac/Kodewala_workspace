package com.kodewala.collectons6;

class Person {

}

public class Driver2 {

	public static void main(String[] args) {

		String city1 = "Chennai"; // if Object is same then hashCode will be same --> -1887669656

		String city2 = "Chennai"; // -1887669656

		int hash1 = city1.hashCode();

		int hash2 = city2.hashCode();

		System.out.println(hash1);

		System.out.println(hash2);

		Person p1 = new Person();
		Person p2 = new Person();

		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());

	}

}
