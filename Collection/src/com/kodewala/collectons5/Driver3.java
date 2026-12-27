package com.kodewala.collectons5;

//LinkedList --> 30.11.26
import java.util.LinkedList;

public class Driver3 {

	public static void main(String[] args) {

		// Creating LinkedList which can store elements
		LinkedList<Integer> list = new LinkedList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		// addFirst() method
		list.addFirst(5);
		System.out.println(list);

	}

}
