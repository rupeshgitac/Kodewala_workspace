package com.kodewala.exception6;

public class PaymentMgmt {

	public void doPayment(String account, int amount) {

		try {
			// check the balance
			checkBalance(account, amount);

		} catch (InsufficientBalanceException e) {
			throw new FundTransferException(
					"You do not hava enough balance OR " + " in case you have opend the account recently,"
							+ "please wait for 24 hours before doing fund transfer");

		}

	}

	private boolean checkBalance(String account, int amount) throws InsufficientBalanceException {

		boolean checkBalanceStatus = false;
		int balance = 1000; // From database

		if (amount > balance) {
			// balance is not enough
			throw new InsufficientBalanceException(
					account + " does not have enough balance and current balance is " + balance);

		} else {
			// allow to transfer fund
			checkBalanceStatus = true;
		}
		return checkBalanceStatus;
	}
}
