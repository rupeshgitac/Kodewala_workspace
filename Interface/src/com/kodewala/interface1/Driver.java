package com.kodewala.interface1;

public class Driver {

	public static void main(String[] args) {
		
	//	IDiscount id = new IDiscount(); // Interface object cannot be created.
		                                //but Interface can refer object of child class object to call the method
		
		// Interface can refer object of child class object to call the method.
		IDiscount discount = new FlightBooking();
		
		int result = discount.calculateDiscount(100, 10);
		System.out.println(result);
		//discount.calculateDiscount(100, 2);
		

	}

}
