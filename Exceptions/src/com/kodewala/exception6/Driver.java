package com.kodewala.exception6;

public class Driver {

	public static void main(String[] args) {

		System.out.println("Driver.main()...START");

		PaymentMgmt paymentMgmt = new PaymentMgmt();

		try {
			paymentMgmt.doPayment("33825974648", 1200);

		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Driver.main()...END");

	}

}
