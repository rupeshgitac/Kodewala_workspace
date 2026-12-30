package com.kodewala.exception2;

public class InvoiceService {

	public void generateInvoice() {

		// Get customers and order details from database
		// [Connect with database--> create db connection] + [get details from db]
		try {
			connectDatabase(); // creating connection
			String name = "afjjj";
			name.lastIndexOf("a");
			System.out.println("Generating an invoice....");
			// closing connection
			System.exit(0); // killing JVM --> finally block will not execute
			closeDbConnection();
			
		} catch (Exception e) {
			System.out.println("some exception");
			e.printStackTrace();
			
		} finally {  // mandatory executable block whether the exception occurs or not
			System.out.println("I am inside finally block....");
		}

	}

	private void connectDatabase() { // Connection Object

		System.out.println("Connecting to DB");
	}

	private void closeDbConnection() { // Connection Object

		System.out.println("Closing connecting");
	}

}
