package com.kodewala.exception3;

public class Driver1 {

	public static void main(String[] args) {

		Driver1 driver1 = new Driver1();
		int result = driver1.calcDiscount(100, 10);
		System.out.println(result);

	}

	private int calcDiscount(int amount, int disc) {

		int finalAmt = 0;

		try {

			finalAmt = amount - (amount * disc / 100); // risky ?
			return finalAmt;  // 90

		} catch (Exception e) {
			
			System.out.println("some exception");
			e.printStackTrace();
			
		} finally {

			finalAmt = 110;
			return finalAmt; // 110 --> Because a return statement inside finally overrides the return statement from the try block.
		}
		//return finalAmt;
	}

}
