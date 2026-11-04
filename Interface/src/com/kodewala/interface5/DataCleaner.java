package com.kodewala.interface5;
// example of custom maker interface-->Cleanable class,DataCleaner class ,User class.Driver class(to run the program) 
public class DataCleaner { 

	public void clean(Object obj) { // Here upcasting happens --> Object obj = new User();

		if (obj instanceof Cleanable) {

			System.out.println("Allowed to perform the data cleaning activity!!!");
			// 100 lines....

		} else {
			System.err.println("Not allowed to perform cleaning activity");
		}
	}
}
