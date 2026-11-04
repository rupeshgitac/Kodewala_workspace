package com.kodewala.interface2;


/**
 * in 2010 - MMT
 */
public interface IBooking {

	// what to do ?
	public abstract Booking book();

	public abstract void cancelBooking(); // In Interface all method are public and abstract by default.

	public abstract Booking checkStatus(); // In Interface all method are public and abstract by default --> public abstract void checkStatus(); 
                               // void checkStatus(); --> public abstract void checkStatus(); --> whether you write public and abstract or not it will be considered automatically.
	 //void search(); // by default --> public abstract void search();

	 SearchResult search();  // public abstract SeaechResult search();
	 

	// public default void autoUpgrade(); // every class has to implement autoUpgrade() method.
	// method--> this is biggest disadvantage --> up to java 1.7 or Before

	/**
	 * from java 8 , default method is introduced in java 8.
	 * Here 'default' is keyword not access modifier
	 *This method[autoUpgrade() method] is optional --> No need to implement this method
	 * in every class. only those class will implement who is required.here only
	 * TrainBooking class requires to implement autoUpgrade() method.
	 */
	 
	 //1. default method(optional)--> introduced in java 8
	public default void autoUpgrade() { // now some of the classes need to implement whoever is required. not all class.

		// 500 lines(checking status, connecting with database(25 lines),upgrading)
		connectToDB();
		System.out.println("IBooking.autoUpgrade().......");
	}
	
	public default void sendNotification() { // now some of the classes need to implement whoever is required. not all class.

		// 200 lines(connect to database(DB)(25 lines), get user details and send notification)
		connectToDB();
		System.out.println("IBooking.sendNotification().......");
	}
	
	
	// 2. static method --> introduced in java 8
	// common or utility method
	public static void printTicket(String path, String contents) {
		
		// connectToDB(); // error because --> private void connectToDB() is non-static method --> if private static void connectToDB() then no error

		// 200 lines --> printing the ticket
		System.out.println("Printing ticket..static method...");
	}
	
	
	/**connecting to database is common part in autoUpgrade() method and sendNotification() method-->
	 * this is code duplication-->default method introduce code duplication within the interface and this is the drawback of default method.
	 * that's why java 9 introduced private method in interface.this will help to avoid code duplication.  */

	// private method introduced in java 9(here private is not access modifier. to use private method ,our jre version must be 9 or greater.
	private void connectToDB() {
		
		System.out.println("IBooking.connectToDB()");
	}
}



// backward compatibility--> if you are adding new functionality,previous functionality should not be broken. 