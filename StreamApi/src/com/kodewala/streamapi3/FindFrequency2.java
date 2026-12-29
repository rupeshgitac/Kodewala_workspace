package com.kodewala.streamapi3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

//Task: find frequency of each character --> most imp interview question
public class FindFrequency2 {

	public static void main(String[] args) {

		String str = "Apple";

		Map<Character, Long> output = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c,LinkedHashMap::new, Collectors.counting()));
		
		System.out.println(output); // {A=1, p=2, l=1, e=1}

	}

}
