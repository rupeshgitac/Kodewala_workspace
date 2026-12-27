package com.kodewala.collectons9;

public class Customer {

	String firstName;
	String lastName;
	String email;

	public Customer(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

	@Override
	public boolean equals(Object obj) {
		Customer c = (Customer) obj;
		return c.firstName.equals(this.firstName) & c.lastName.equals(this.lastName) & c.email.equals(this.email);
	}

	@Override
	public int hashCode() {
		return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
	}
}
