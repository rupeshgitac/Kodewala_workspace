package com.kodewala.exception7;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Driver2 {

	public static void main(String[] args) {

		String fileName = "text.xls";
		//FileOutputStream fis = null;

		
		// Only [AutoCloseable classes] we can write inside try with resources
		try (  FileOutputStream fis = new FileOutputStream(new File(fileName))  ){ // this is called (try with resources)--> it help us to close the connection automatically.here we don't need to write finally block from java 7
			
			//fis = new FileOutputStream(new File(fileName)); // creating connection with file system
			// 100 lines business logic
			String name = "asdjdb";
			name.charAt(0); // NullPointerException --> NPE

		} catch (FileNotFoundException e) {
			e.printStackTrace();

		} catch (IOException e) {
			e.printStackTrace();
		} 
		// fis will be closed automatically
	}

}
