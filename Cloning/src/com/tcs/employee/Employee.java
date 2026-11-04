package com.tcs.employee;

public class Employee implements Cloneable { // Level-1 // Object inside object is called nested object --> here Address object inside Employee object

	String name; // copy
	String empCode; // copy
	Address address; // shallow cloning copy only reference not object.
	                 // deep cloning copy the object
	                 // HAS-A relationship --> Employee HAS-A Address

	public Employee(String name, String empCode, Address address) {
		super();
		this.name = name;
		this.empCode = empCode;
		this.address = address;
	}
	// https://github.com/rupeshgitac/Kodewala_workspace.git

	@Override
	public Object clone() throws CloneNotSupportedException {
		
		Employee e = (Employee) super.clone();
		e.address = (Address)address.clone();
		return e;
	}
}
