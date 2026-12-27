package com.kodewala.collectons12;
// 07.12.26
import java.util.TreeSet;

class Employee implements Comparable<Employee> {

	@Override
	public int compareTo(Employee o) {
		return 0;
	}
}

public class Driver { // TreeSet

	public static void main(String[] args) {

		TreeSet<Employee> ts = new TreeSet<Employee>();

		ts.add(new Employee());
		ts.add(new Employee());
		ts.add(new Employee());

		System.out.println(ts);
	}

}
