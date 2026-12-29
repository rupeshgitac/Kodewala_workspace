package com.kodewala.streamapi4;
// Task: find second maximum salary from Employee object
import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		
		List<Employee> employees = Arrays.asList(

			    new Employee(101, "Sachin", 50000),
			    new Employee(102, "Rahul", 70000),
			    new Employee(103, "Amit", 90000),
			    new Employee(104, "Vikash", 50000),
			    new Employee(105, "Ankit", 95000),
			    new Employee(106, "Manoj", 90000),
			    new Employee(107, "Sumit", 92000)

			);
		
		Employee emp = employees.stream()
                                .distinct()
                                .sorted((a, b) -> Integer.compare(b.getSalary(), a.getSalary()))
                                .skip(1)
                                .findFirst()
                                .get();
		
		System.out.println(emp);
            
	}

}
