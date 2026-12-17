package com.collectionsframework;

import java.util.Objects;

public class Employee {

	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}



	@Override
	public int hashCode() {
		return Objects.hash(id,name,salary);
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(this == obj) {
			return true;
		}
		
		if(obj==null || getClass() != obj.getClass()) {
			return false;
		}
		
		Employee e=(Employee) obj;
		
		return id==e.id && Objects.equals(name, e.name) && salary==e.salary;
	}
}
