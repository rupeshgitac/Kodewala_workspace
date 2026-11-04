package com.kodewala.interface3;

/*
 * Functional Interface must have only one abstract method.but concrete method can be any number.
 * it is introduced to implement the lambda expression.
 */
@FunctionalInterface
public interface IAccountOpening { 

	void openAccount();// only one abstract method - SAM--> Single Abstract Method
	                  // void openAccount(); --> public abstract void openAccount();
	
	default void addBenificiary() {  // addBenificiary() is concrete method.
		
	}

}
