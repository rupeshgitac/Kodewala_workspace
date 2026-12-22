package com.tcs.employee;

public class Driver1 {

	Address address;
	Employee emp1;
	Employee clonedEmp;

	public void doSomething() throws CloneNotSupportedException {

		address = new Address("16th Main", "27th Cross", "Bangalore");

		emp1 = new Employee("Kodewala", "kw123", address);

		clonedEmp = (Employee) emp1.clone(); // by default cloning will be shallow copy

		emp1.address.city = "Hyd";

		System.out.println(emp1.address.city);
		System.out.println(clonedEmp.address.city);

		/*
		 * emp1 = null; // This is eligible for garbage collector, now this object can be removed by garbage collector 
		 * address = null; // This is eligible for garbage collector
		 */

		// 500 lines

	}

	public static void main(String[] args) throws CloneNotSupportedException {
		
	}
}
