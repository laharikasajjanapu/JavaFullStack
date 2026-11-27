package com.oops;

public class EmployeeEntity {

	private int empId;
	private String empName;
	private double salary;

	public EmployeeEntity(int empId, String empName, double salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	void display() {
		System.out.println("Employee Id      :" + empId);
		System.out.println("Employee Name    :" + empName);
		System.out.println("Employee salary  :" + salary);
	}

}
