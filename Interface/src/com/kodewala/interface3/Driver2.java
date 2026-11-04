package com.kodewala.interface3;

public class Driver2 {

	public static void main(String[] args) {

		IAcoount2 account = (name, address, balance) -> {
			
			System.out.println("Openning Account...for "+ name);
			//System.out.println(address);
			//System.out.println(balance);


			
			return "Account opened";
		};

	String result = account.openAccount("Kodewala", "BTM Bangalore", 10000);
	System.out.println(result);

	}
}
