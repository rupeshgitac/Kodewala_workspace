package com.kodewala.collectons5;

//LinkedList --> 30.11.26
import java.util.LinkedList;

public class Driver4 {

	public static void main(String[] args) {

		// Creating LinkedList which can store elements 
		LinkedList<Integer> list = new LinkedList<Integer>();

		list.add(10);
        list.add(20);
        list.add(40);

        // add(index, element) – Add at a specific index
        list.add(2, 30);
		
		System.out.println(list);

	}

}
