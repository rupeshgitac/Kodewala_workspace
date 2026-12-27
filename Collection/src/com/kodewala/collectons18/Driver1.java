package com.kodewala.collectons18;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) {

		// Task: Write a program to add element to the given list ad delete some of the element while iteration.
		
		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("Bangalore");
		list.add("Gurugram");
		list.add("Ahmedabad"); // till here --> modCount = 4, expectedmodCount = 4

		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) {

			String element = itr.next();

			// remove the element at index 2nd
			list.remove(2); // ConcurrentModificationException

			System.out.println(element); 
		}
	}

}
