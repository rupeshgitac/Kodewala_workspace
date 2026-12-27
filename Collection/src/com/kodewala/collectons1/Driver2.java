package com.kodewala.collectons1;

public class Driver2 {

	public static void main(String[] args) {

		int[] products = new int[8]; // it can hold max 8 products,we cannot change size of array once declared.
		                             // if you have 10 products, you need to recreate.
		
		// 1.store the price --> container(box) which holds integer value
		int price[] = { 200, 5000, 100, 200, 300, 500, 2564, 5600 }; // Stored in memory --> Heap --> if want to store permanently --> Store to Database(JDBC)

		// 2.process --> find price value above 1000
		for (int index = 0; index < price.length; index++) {

			int currentPrice = price[index];
			
            // System.out.println("CurrentPrice is : "+currentPrice);
            
			if (currentPrice > 1000) {

				System.out.println(currentPrice);
			}
		}

	}
}
