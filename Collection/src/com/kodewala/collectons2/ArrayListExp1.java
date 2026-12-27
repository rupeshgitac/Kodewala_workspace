package com.kodewala.collectons2;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {

		// default capacity : 10
		ArrayList<String> list = new ArrayList<String>(); // this will grow dynamically

		int TotalElements = Integer.parseInt(args[0]);

		for (int index = 0; index < TotalElements; index++) {

			list.add("SomeElement_" + index);
			
			System.out.println(list);
			
			System.out.println(" Total Elements are : " + list.size());
		}

	}

}
