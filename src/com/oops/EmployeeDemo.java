package com.oops;

class EmployeeCS{
	
	int employeeId;
	String name;
	double salary;
	
	public void work() {
        System.out.println("Employee performs general work");
    }
	
	EmployeeCS(int employeeId,String name,double salary){
		this.employeeId=employeeId;
		this.name=name;
		this.salary=salary;
	}
	
}

class Developer1 extends EmployeeCS{
	
	private String programmingLanguage;
	private String projectName;
	
	Developer1(int employeeId,String name,double salary){
		super(employeeId,name,salary);
	}
	
	public void setProgrammingLanguage(String programmingLanguage) {
		this.programmingLanguage=programmingLanguage;
	}
	
	public String getProgrammingLanguage() {
		return programmingLanguage;
	}
	
	public void setProjectName(String projectName) {
		this.projectName=projectName;
	}
	
	public String getProjectName() {
		return projectName;
	}
	
	@Override
    public void work() {
        System.out.println(name + " develops software using " + programmingLanguage);
    }
	
}

class Tester extends EmployeeCS{
	
	private String testingTool;
	private String testingType;
	
	Tester(int employeeId,String name,double salary){
		super(employeeId,name,salary);
	}
	
	public void setTestingTool(String testingTool) {
		this.testingTool=testingTool;
	}

	public String getTestingType() {
		return testingType;
	}

	public void setTestingType(String testingType) {
		this.testingType = testingType;
	}

	public String getTestingTool() {
		return testingTool;
	}
	
	@Override
	public void work() {
	    System.out.println(name + " tests software using " + testingTool);
	}
	
}

class Manager extends EmployeeCS{
	
	private int teamSize;
	private String department;
	
	Manager(int employeeId,String name,double salary){
		super(employeeId,name,salary);
	}
	
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
	@Override
	public void work() {
	    System.out.println(name + " manages a team of " + teamSize + " employees");
	}
	
}


public class EmployeeDemo{

	public static void main(String[] args) {
		Developer1 d=new Developer1(101,"Laharika",50000);
		Tester t=new Tester(202,"Vennela",60000);
		Manager m=new Manager(301,"Rasagna",65000);
		
		d.setProgrammingLanguage("Java");
		d.setProjectName("Banking Application");
		
		System.out.println("----- Developer Details -----");
        System.out.println("Employee ID   : " + d.employeeId);
        System.out.println("Name          : " + d.name);
        System.out.println("Salary        : " + d.salary);
        System.out.println("Programming Language: " + d.getProgrammingLanguage());
        System.out.println("Project Name: " + d.getProjectName());
        d.work();
		
		t.setTestingTool("Selenium");
		t.setTestingType("Automation Testing");
		
		System.out.println("\n----- Tester Details -----");
        System.out.println("Employee ID     : " + t.employeeId);
        System.out.println("Name            : " + t.name);
        System.out.println("Salary          : " + t.salary);
        System.out.println("Testing Tool    : " + t.getTestingTool());
        System.out.println("Testing Type    : " + t.getTestingType());
        t.work();
		
		m.setDepartment("IT");
		m.setTeamSize(10);
		
		System.out.println("\n----- Manager Details -----");
        System.out.println("Employee ID     : " + m.employeeId);
        System.out.println("Name            : " + m.name);
        System.out.println("Salary          : " + m.salary);
        System.out.println("Team Size       : " + m.getTeamSize());
        System.out.println("Department      : " + m.getDepartment());
        m.work();
		
		
		
	}

}
