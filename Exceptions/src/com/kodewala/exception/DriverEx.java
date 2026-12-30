package com.kodewala.exception;
// Exception
class Account{
	
}
public class DriverEx {

	public static void main(String[] args) {

		System.out.println("Driver.main()..START");

		String name = args[0]; 
		int marks = Integer.parseInt(args[1]); 
		
		System.out.println(name);
		System.out.println(marks);

		
		int amount = 100;
		int part = 0;
		int total = amount/part;
		
		System.out.println(total);
		
		Account account = null;
 
		//String name = args[0]; // reading from command line argument
		//String address = args[1]; // reading from command line argument

		//System.out.println(name);
		//System.out.println(address);
		//String name = "ABCD";
		
		//String name = null; // this may be null  // NullPointerException

		// name.length()--> performing operation on name and calculating the total length
		//System.out.println(account.hashCode()); // --> null.whatever()--> NullPointerException-->terminated

		System.out.println("TO.DO....");
		System.out.println("TO.DO....");
		System.out.println("TO.DO....");
		System.out.println("TO.DO....");
		System.out.println("TO.DO....");
		System.out.println("Driver.main()..END");

	}

}
