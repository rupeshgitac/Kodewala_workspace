package com.kodewala.collectons1;

import java.util.ArrayList;

public class ArrayListExp3 {

	public static void main(String[] args) {

		ArrayList<Integer> salary = new ArrayList<Integer>();

		salary.add(20000);
		salary.add(25000);
		salary.add(30000);

		System.out.println(salary);
		
		System.out.println(salary.size());
		
		salary.set(1, 50000);
		
		System.out.println(salary);
		
	}

}
