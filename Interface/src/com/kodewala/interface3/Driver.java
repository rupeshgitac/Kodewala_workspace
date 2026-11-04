package com.kodewala.interface3;

public class Driver {

	public static void main(String[] args) {

		IAcoount1 account = ()-> { System.out.println("Openning Account...");};
			
		account.openAccount();
	}

}
