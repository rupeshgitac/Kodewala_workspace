package com.kodewala.streamapi3;

import java.util.Map;
import java.util.stream.Collectors;

//Task: find frequency(occurrence) of each character --> most imp interview question
public class FindFrequency {

	public static void main(String[] args) {

		String str = "Apple";

		Map<Object, Long> output = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		// We can take Map<Character, Long> also --> see FindFrequency2 class
		
		System.out.println(output); // {p=2, A=1, e=1, l=1} --> we want output like {A=1, p=2, l=1, e=1} then we need to use LinkedHashMap instead of the default HashMap. --> see FindFrequency2 class
	}

}
