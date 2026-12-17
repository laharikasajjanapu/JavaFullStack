package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(101, "Rahul", 35000);
		Employee e2 = new Employee(102, "Priya", 45000);
		Employee e3 = new Employee(103, "Arjun", 50000);
		Employee e4 = new Employee(104, "Sneha", 40000);
		Employee e5 = new Employee(105, "Kiran", 55000);
		Employee e6 = new Employee(101, "Rahul", 35000);
		Employee e7 = new Employee(102, "Priya", 45000);
		
		Set<Employee> s=new HashSet<>();
		
		s.add(e1);
		s.add(e2);
		s.add(e3);
		s.add(e4);
		s.add(e5);
		s.add(e6);
		s.add(e7);
		
		System.out.println(s);

	}

}
