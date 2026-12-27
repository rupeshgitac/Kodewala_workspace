package com.kodewala.collectons8;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

		// default capacity : 16
		// Load Factor(LF) : 0.75 --> 75%
		// Threshold(TH) : 16*0.75 = 12
		// Once you add more than 75% of the element (TH > 12)(in this case if you are adding 13th element) then capacity will be doubled--> 16*2 = 32
		Set<String> set = new HashSet<String>();
		
		set.add("BLR1"); // 1st element
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12"); // 12th element --> here capacity : 16
		
		System.out.println(set.size());
		System.out.println(set);
		
		set.add("BLR13"); // 13th element --> here capacity : 32
		
	}
}
