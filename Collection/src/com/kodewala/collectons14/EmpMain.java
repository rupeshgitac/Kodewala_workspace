package com.kodewala.collectons14;

import java.util.Set;
import java.util.TreeSet;

public class EmpMain {

    public static void main(String[] args) {

        Set<Employee> employees = new TreeSet<Employee>();

        Employee e1 = new Employee("Rakesh", 101);
        Employee e2 = new Employee("Rakesh", 102);
        Employee e3 = new Employee("Amit", 103);
        Employee e4 = new Employee("Suraj", 104);

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);

        System.out.println("Total Employees: " + employees.size());

        for (Employee e : employees) {

            System.out.println(e.employeeName + " - " + e.employeeId);
        }
    }
}
