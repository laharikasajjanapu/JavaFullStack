package com.oops;


public class EmployeePortalDemo{
	
	public static void main(String[] args) {
		
		EmployeeService e1=new EmployeeEntity(101,"Laharika",30000);
		
		EmployeeService e2=new EmployeeEntity(102,"rasagna",20000);
		
		EmployeeService e3=new EmployeeEntity(103,"Sahasra",15000);
		
		EmployeeService[] employees= {e1,e2,e3};
		
		for(EmployeeService e:employees) {
			e.addEmp();
			e.checkSal();
		}
		
	}
}
