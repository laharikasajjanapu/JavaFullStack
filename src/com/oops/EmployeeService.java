package com.oops;

public abstract class EmployeeService implements EmployeePortal {
	
	private int empId;
	private String empName;
	private double salary;


	public EmployeeService(int empId, String empName, double salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}

	public void addEmp() {
		
		System.out.println(empName + "added successfully");
		
	}

	public void deleteEmp() {
		System.out.println(empName + "deleted successfully");
	}

	public void checkSal() {
		
		System.out.println(empName + "salary is : " + salary);
	}

	public void grantPromotion() {
		
		salary=salary+(salary * 0.10);
		System.out.println(empName + "promoted successfully ");
		System.out.println("New Salary : "+ salary);
	}

}
