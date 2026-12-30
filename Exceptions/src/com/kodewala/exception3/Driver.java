package com.kodewala.exception3;
// Interview question
public class Driver {

	public static void main(String[] args) {

		Driver driver = new Driver();
		int result = driver.calcDiscount(100, 10);
		System.out.println(result);
	}

	private int calcDiscount(int amount, int disc) {

		int finalAmt = 0;

		try {

			finalAmt = amount - (amount * disc / 100); // risky ?
			return finalAmt; // 90 --> return value has been decided

		} catch (Exception e) {

			System.out.println("some exception");
			e.printStackTrace();
		} finally {
			finalAmt = 110;
			return finalAmt; // if we return from finally the output will be 110
			                 //110 --> Because a return statement inside finally block overrides the return statement from the try block.
		}
		//return finalAmt;  // 90 --> if we do not return from finally then output will be 90
	}

}
