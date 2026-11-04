package com.kodewala.interface1;
// Interface must have only public access modifier.
// Java version 1.7 OR 7 OR Before
public interface IDiscount { // What

	  int MAX_VALUE = 100; // In Interface all the variables are public static final by default whether you are writing (public static final) or not
	                       // int MAX_VALUE = 100; --> public static final int MAX_VALUE = 100; --> constant
	  
	 // public static final int MAX_VALUE = 100; // constant --> means value cannot be reassign --> means in place of 100 we cannot reassign any value like 200,300,.. etc
	  
	// public abstract int calculateDiscount // How
	public abstract int calculateDiscount(int amount, int rate); // abstract--> idea or thought

	 void calculateDiscountTax(int tax); // In Interface all the method public and abstract by default whether you are writing (public abstract) or not
	                                 // void calculateDiscount(int tax);--> public abstract void calculateDiscount(int tax);
}
