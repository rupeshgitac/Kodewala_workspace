package com.kodewala.collectons15;
// Map --> 11.12.26
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

		Set<String> set = new HashSet<String>(); // internally HashMap is created
		set.add("xyz"); // internally it uses HashMap --> Key = xyz, Value = ? --> some dummy value  ==> Key is supplied by user and Value is supplied by system
		System.out.println();
		
		// Storing Key(in this case Key must be unique) and Value(Value can be duplicate)
		Map<String, String> map = new HashMap<String, String>(); // default capacity --> 16

		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "AMR");
		map.put("GJ", "Gandhinagar1"); // Duplicate keys are not allowed.Duplicate values are allowed.
		map.put("GJ", "Gandhinagar2"); // Key will be unique --> here map.put("GJ", "Gandhinagar1"); and map.put("GJ", "Gandhinagar2");--> here GJ will come only once and value is override from Gandhinagar1 to Gandhinagar2
		map.put("PB", "CG");
		map.put("HR", "CG");
		map.put(null, null); // Only one Key can be null. but Value can be multiple null
		map.put(null, "MZ");

		System.out.println(map);
		System.out.println(map.get("KA"));
	}
}
