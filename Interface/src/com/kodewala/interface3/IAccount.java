package com.kodewala.interface3;

public interface IAccount extends IAccountMgmt { // It is not functional interface because here two abstract method is exist.
                                                 // openAccount() method from this(IAccount) interface and accountDetails() from IAccountMgmt interface
	
	void openAccount();// one abstract method --> SAM(Single Abstract Method) + one abstract method from IAccountMgmt
	// void openAccount(); --> public abstract void openAccount();

	default void addBenificiary() { // addBenificiary() is concrete method.

	}
}
