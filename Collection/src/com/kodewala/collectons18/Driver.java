package com.kodewala.collectons18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver {

	public static void main(String[] args) {

		// 1st
		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("Bangalore");
		
		
		// 2nd
		List<String> list1 = Arrays.asList("BLR", "DL", "AHM","Agra"); // fix capacity // this will give immutable list(unmodifiable list)
		// trying to modify it
		 //list1.add("Mysore"); // if you trying to modify, it will give you UnsupportedOperationException
		//list1.remove(0); // UnsupportedOperationException
		
		// Note: we cannot perform add() & remove() operation but we can perform set() operation here
		list1.set(2, "Mysore");
		System.out.println(list1);
		
		Collections.sort(list1);
		System.out.println(list1);
		
		List<String> unmodifiableList = Collections.unmodifiableList(list);  // it gives the unmodifiableList. Read only
		unmodifiableList.set(0, "something");  // UnsupportedOperationException
	}
}