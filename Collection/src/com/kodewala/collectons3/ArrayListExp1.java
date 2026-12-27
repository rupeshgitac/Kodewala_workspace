package com.kodewala.collectons3;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {

		// default capacity : 10
		ArrayList<String> list = new ArrayList<String>(); // this will grow dynamically

		list.add("Bangalore");
		list.add("Chennai");
		list.add("Mysore");
		list.add("Hyderabad");
		list.add("Delhi");
		
		list.add("Bangalore");
		list.add("Chennai");
		list.add("Mysore");
		list.add("Hyderabad");
		list.add("Delhi");
		
		list.add("Jaipur");
		
		System.out.println(list);

	}

}
