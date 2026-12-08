package com.oops.employeeportal;

import java.util.Scanner;

public class EmployeeMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EmployeeService service = new EmployeeService();

		while (true) {

			System.out.println("\n===== EMPLOYEE PORTAL =====");
			System.out.println("1. Add Employee");
			System.out.println("2. View Employee Details");
			System.out.println("3. Update Employee Details");
			System.out.println("4. View Salary");
			System.out.println("5. Apply Leave");
			System.out.println("6. Exit");

			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.print("Enter Employee ID: ");
				int id = sc.nextInt();

				sc.nextLine();

				System.out.print("Enter Employee Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Department: ");
				String department = sc.nextLine();

				System.out.print("Enter Salary: ");
				double salary = sc.nextDouble();

				Employee employee = new Employee(id, name, department, salary);
				service.addEmployee(employee);
				break;

			case 2:
				service.viewEmployeeDetails();
				break;

			case 3:
				service.updateEmployeeDetails();
				break;

			case 4:
				service.viewSalary();
				break;

			case 5:
				service.applyLeave();
				break;

			case 6:
				System.out.println("Exiting Employee Portal");
				sc.close();
				return;

			default:
				System.out.println("Invalid choice");
			}
		}
	}
}