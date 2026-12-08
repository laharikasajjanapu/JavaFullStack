package com.oops.employeeportal;

import java.util.Scanner;

public class EmployeeService implements EmployeeOperations {

	Employee[] employees = new Employee[10];
	int count = 0;
	Scanner sc = new Scanner(System.in);
	
	
	public void addEmployee(Employee employee) {
		if (count < employees.length) {
			employees[count] = employee;
			count++;
			System.out.println("Employee added successfully");
		} else {
			System.out.println("Employee storage is full");
		}
	}
	
	public void viewEmployeeDetails() {

		System.out.print("Enter Employee ID: ");
		int id = sc.nextInt();

		for (int i = 0; i < count; i++) {

			if (employees[i].getEmployeeId() == id) {

				System.out.println("\nEmployee Details");
				System.out.println("Employee ID: " + employees[i].getEmployeeId());
				System.out.println("Employee Name: " + employees[i].getEmployeeName());
				System.out.println("Department: " + employees[i].getDepartment());
				System.out.println("Salary: " + employees[i].getSalary());
				return;
			}
		}

		System.out.println("Employee not found");
	}

	public void updateEmployeeDetails() {

		System.out.print("Enter Employee ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < count; i++) {

			if (employees[i].getEmployeeId() == id) {

				System.out.println("1. Update Name");
				System.out.println("2. Update Department");
				System.out.println("3. Update Salary");
				System.out.println("4. Update All Details");

				System.out.print("Enter your choice: ");
				int choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {

				case 1:
					System.out.print("Enter new name: ");
					employees[i].setEmployeeName(sc.nextLine());
					break;

				case 2:
					System.out.print("Enter new department: ");
					employees[i].setDepartment(sc.nextLine());
					break;

				case 3:
					System.out.print("Enter new salary: ");
					employees[i].setSalary(sc.nextDouble());
					break;

				case 4:
					System.out.print("Enter new name: ");
					employees[i].setEmployeeName(sc.nextLine());

					System.out.print("Enter new department: ");
					employees[i].setDepartment(sc.nextLine());

					System.out.print("Enter new salary: ");
					employees[i].setSalary(sc.nextDouble());
					break;

				default:
					System.out.println("Invalid choice");
					return;
				}

				System.out.println("Employee details updated successfully");
				return;
			}
		}

		System.out.println("Employee not found");
	}

	public void viewSalary() {

		System.out.print("Enter Employee ID: ");
		int id = sc.nextInt();

		for (int i = 0; i < count; i++) {

			if (employees[i].getEmployeeId() == id) {

				System.out.println("Employee Name: " + employees[i].getEmployeeName());
				System.out.println("Salary: " + employees[i].getSalary());
				return;
			}
		}

		System.out.println("Employee not found");
	}


	public void applyLeave() {

		System.out.print("Enter Employee ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < count; i++) {

			if (employees[i].getEmployeeId() == id) {

				System.out.print("Enter leave reason: ");
				String reason = sc.nextLine();

				System.out.println("Leave applied successfully");
				System.out.println("Employee Name: " + employees[i].getEmployeeName());
				System.out.println("Leave Reason: " + reason);
				return;
			}
		}

		System.out.println("Employee not found");
	}
}