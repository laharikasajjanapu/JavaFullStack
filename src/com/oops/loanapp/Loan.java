package com.oops.loanapp;

import java.util.Scanner;

public class Loan {

	static Scanner sc = new Scanner(System.in);

	// Store the inputs
	double salary;
	int cibil;
	String aadhar, pan, phone;

	// Store verification results
	boolean aadharStatus, panStatus, phoneStatus,salaryStatus;

	// Get salary
	double getEmployeeSalary() {
		System.out.println("Enter your salary:");
		salary = sc.nextDouble();
		return salary;
	}

	// Get CIBIL score
	int getCibiliScore() {
		System.out.println("Enter CIBIL Score:");
		cibil = sc.nextInt();
		return cibil;
	}

	// Calculate ROI using already entered CIBIL
	double getROI() {
		double roi = 14.0;

		if (cibil >= 800 && cibil <= 900) {
			System.out.println("Excellent: Lowest rates");
			roi -= 5;
		} else if (cibil >= 750 && cibil < 800) {
			System.out.println("Favourable: Competitive rates");
			roi -= 4;
		} else if (cibil >= 650 && cibil < 750) {
			System.out.println("Acceptable: Higher rates");
			roi -= 3;
		} else if (cibil >= 550 && cibil < 650) {
			System.out.println("Fair: Difficult approval");
			roi -= 2;
		} else if (cibil >= 300 && cibil < 550) {
			System.out.println("Poor: High risk");
			roi -= 1;
		} else {
			System.out.println("Invalid CIBIL Score");
		}

		return roi;
	}

	// Aadhaar verification
	boolean isAadharValid() {
		System.out.println("Enter your Aadhaar Number:");
		aadhar = sc.next();

		aadharStatus = aadhar.matches("[2-9][0-9]{11}");
		return aadharStatus;
	}

	// PAN verification
	boolean isPanValid() {
		System.out.println("Enter your PAN Number:");
		pan = sc.next();

		panStatus = pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
		return panStatus;
	}

	// Phone verification
	boolean isPhoneValid() {
		System.out.println("Enter your Phone Number:");
		phone = sc.next();

		phoneStatus = phone.matches("[6-9][0-9]{9}");
		return phoneStatus;
	}

	// Salary verification
	public boolean isSalaryEligible() {
		if(salary >= 500000) {
			salaryStatus=true;
		}
		return salaryStatus;
	}

	// Driving licence verification
	public boolean isDrivingLicenceValid() {
		System.out.println("Enter your Driving Licence Number:");

		String licence = sc.next();

		return licence.matches("[A-Z]{2}[0-9]{2}[0-9]{11}");
	}

	// Property documents verification
	public boolean getDocumentsValid() {
		System.out.println("Are property documents valid? (yes/no)");

		String documents = sc.next();

		return documents.equalsIgnoreCase("yes");
	}

	public boolean isPropertyDocumentsValid() {
		return getDocumentsValid();
	}

	// Bank statement verification
	boolean isBankStatementStatus;

	public boolean isBankStatementValid() {

	    System.out.println("Do you have 6 months bank statement? (yes/no)");

	    String statement = sc.next();

	    isBankStatementStatus = statement.equalsIgnoreCase("yes");

	    return isBankStatementStatus;
	}

	// Display common details without asking again
	public void displayDetails() {

		System.out.println("Employee Salary			: " + salary);
		System.out.println("CIBIL Score				: " + cibil);
		System.out.println("Aadhar Verification		: " + (aadharStatus ? "Valid" : "Invalid"));
		System.out.println("PAN Verification		: " + (panStatus ? "Valid" : "Invalid"));
		System.out.println("Phone Verification		: " + (phoneStatus ? "Valid" : "Invalid"));
		System.out.println("Salary Eligibility      : " + (salaryStatus ? "Valid" : "Invalid"));
	}
}