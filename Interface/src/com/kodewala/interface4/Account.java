package com.kodewala.interface4;

public class Account implements Cloneable { // Cloneable gives permission so that object of this class can be copied/cloned
                                            // here Account is instance of Cloneable
	String name;
	String address;
	String accNo;
	
	public Account(String name, String address, String accNo) {
		super();
		this.name = name;
		this.address = address;
		this.accNo = accNo;
	}
	@Override
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone();
	}
}
