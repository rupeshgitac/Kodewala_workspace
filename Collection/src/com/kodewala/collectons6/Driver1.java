package com.kodewala.collectons6;

public class Driver1 {

	public static void main(String[] args) {

		String city1 = "Chennai"; // if Object is same then hashCode will be same --> -1887669656

		String city2 = "Chennai";  // -1887669656

		int hash1 = city1.hashCode();

		int hash2 = city2.hashCode();

		System.out.println(hash1);

		System.out.println(hash2);

	}

}
