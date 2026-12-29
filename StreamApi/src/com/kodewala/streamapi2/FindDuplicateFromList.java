package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicateFromList {

	public static void main(String[] args) {
		
		// Task: find duplicate from the list without using stream API --> most important question for interview
		List<String> cities = Arrays.asList("Bangalore","Chennai","Hyderabad","Chandigarh","Bangalore","Mysore","Hyderabad","Gurugram");

		// Set
		 Set<String> set = new HashSet<>(); // does not allow duplicate
		 
		 // for-each loop
		 for(String city : cities) {
			 
			boolean isAdded =  set.add(city); // return false if element already exist
			
			if(isAdded == false) {
				System.out.println(city);
			}
			 
		 }
		
	}

}
