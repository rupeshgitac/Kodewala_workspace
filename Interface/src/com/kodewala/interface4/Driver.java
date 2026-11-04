package com.kodewala.interface4;

public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException {

		Account acc = new Account("Kodewala Accademy", "BTM Bangalore", "3648008792");


		//Account clonedObjectOfAcc = (Account) acc.clone(); // trying to clone(xerox/copy

		//System.out.println(clonedObjectOfAcc.accNo);

		/*if (acc instanceof Cloneable) {

			System.out.println("true...allowed to perform the activity...");
		} else {
			System.out.println("false");

		}*/
	}

}
