package com.kodewala.error;
// Error-->OutOfMemoryError-> Heap does not have enough for new object,StackOverFlowError,VirtualMachineError
public class Driver {

	public static void main(String[] args) {

		Driver driver = new Driver();

		driver.m1();
	}

	public void m1() {

		System.out.println("Driver.m1()");

		m2();
	}

	public void m2() {

		System.out.println("Driver.m2()");

		m1();
	}
}
