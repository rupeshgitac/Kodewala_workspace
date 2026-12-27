package com.kodewala.collectons8.p1;

import java.util.HashSet;
import java.util.Set;

public class Driver3 {

	public static void main(String[] args) {

		Employee e1 = new Employee("Rakesh");
		Employee e2 = new Employee("Rakesh");

		System.out.println(e1.equals(e2)); // false (because instead of String class, equals() method compare the reference i.e same as '==' not the content. here references are different that's why it will return false). ==> after Override the equals() method it will return true 
                                           // String class already overridden equals() method that's why in String class equals() method will compare the content instead of references. if content same then it will return true
		
		System.out.println(e1.hashCode()+", "+e2.hashCode());
		Set<Employee> set = new HashSet<Employee>();
		
		set.add(e1);
		set.add(e2);
		System.out.println(set.size());
	}

}

class Employee {

	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
}
