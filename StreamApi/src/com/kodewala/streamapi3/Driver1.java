package com.kodewala.streamapi3;

public class Driver1 {

	public static void main(String[] args) {
		
		String str = "Apple";
		
		//str.chars().forEach(a -> System.out.println(a));
		
		str.chars().mapToObj(c -> (char) c).forEach(a -> System.out.println(a));

	}

}
