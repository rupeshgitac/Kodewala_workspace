package com.kodewala.exception5;

public class AccountMgmt {

	void openAccount(String name, String address) {

		System.out.println("AccountMgmt.openAccount()...START");

		activateAccount("33458974654");

		System.out.println("AccountMgmt.openAccount()...END");

	}

	private void activateAccount(String accNo) {

		System.out.println("AccountMgmt.activateAccount()...START");

		try {

			checkAccountStatus(null);

		} catch (Exception e) {

			e.printStackTrace();
		}

		System.out.println("AccountMgmt.activateAccount()...END");

	}

	private boolean checkAccountStatus(String accNo) throws Exception {

		try {

			accNo.startsWith("SBI"); // NPE(NullPointerException)--> risk code

		} catch (NullPointerException e) {
			// Handle it or throw
			// throw means--> create new exception object and throw it to the caller
			throw new Exception("Account number is not starting with SBI");
		}

		return false;
	}
}
