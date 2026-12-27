package com.kodewala.collectons14;

public class Employee implements Comparable<Employee> {

	String employeeName;
	int employeeId;

	public Employee(String employeeName, int employeeId) {

		this.employeeName = employeeName;
		this.employeeId = employeeId;
	}

	@Override
	public int compareTo(Employee e) {

		System.out.println("New Employee: " + this.employeeName + ", Existing Employee: " + e.employeeName);

		return this.employeeName.compareTo(e.employeeName);
	}
}