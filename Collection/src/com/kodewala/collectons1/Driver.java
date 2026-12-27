package com.kodewala.collectons1;
// Collection Framework --> 23.11.26(started)
public class Driver {

	public static void main(String[] args) {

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
