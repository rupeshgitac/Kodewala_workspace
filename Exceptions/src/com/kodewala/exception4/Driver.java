package com.kodewala.exception4;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Driver {

	public static void main(String[] args) {

		String name = null;
		System.out.println(name.length()); // NullPointerException(NPE)--> Unchecked or runtime exception

		// checked exception or compile time exception
		String className = "com.kodewala.exception4.Driver";
		try {

			Class.forName(className); // loading the class into memory
			System.out.println("class loaded");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();

		}
	}

}
