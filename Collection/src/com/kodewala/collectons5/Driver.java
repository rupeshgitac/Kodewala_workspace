package com.kodewala.collectons5;

//LinkedList --> 30.11.26
import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {

		// Creating LinkedList which can store elements 
		LinkedList<String> list = new LinkedList<String>();

		list.add("BLR");
		list.add("Chennai");
		list.add("Hyderabad");
		list.add("Mysore");
		list.add("Delhi");
		list.add("Ahmedabad");
		list.add("Chandigarh");
		
		list.add("Ahmedabad");
		
		System.out.println(list);

	}

}
