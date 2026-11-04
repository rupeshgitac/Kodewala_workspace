package com.kodewala.interface5;

public class Driver {

	public static void main(String[] args) {

		User user = new User("KW123","Kodewala Accdemy");
		
		DataCleaner cleaner = new DataCleaner();
		// cleaning the user object
		cleaner.clean(user);
	}

}
