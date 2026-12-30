package com.kodewala.exception;

// Exception Handling
public class Driver1 {

	public static void main(String[] args) {

		System.out.println("Driver1.main()..START");

		Driver1 driver1 = new Driver1();
		driver1.doSomething();

		System.out.println("Driver1.main()..END");

	}

	public void doSomething() {

		System.out.println("Driver1.doSomething()..START");

		String name = null;
		int amount = 100;

		try {
			// Risky code --> code which may throw an exception.
			amount = amount/0; // Arithmetic Exception
			System.out.println(name.length()); // NullPointerException(NPE)--> not handled
			System.out.println("After legth()");
			
		} catch (NullPointerException e) { // This can catch Exception's object and its child object

			System.out.println("Name is null....");
			e.printStackTrace();
		}catch (ArithmeticException e) { // This can catch Exception's object and its child object

			System.out.println("amount cannot be divided by zero");
			e.printStackTrace();
		}
		System.out.println("Driver1.doSomething()..END");
	}
}
