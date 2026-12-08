package com.exceptionhandling;

import java.util.Scanner;

public class VehicleRegistration {

	int customerAge;
	String licenseNumber;
	boolean isDriveTestQualified;
	double amount;
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter your age :");
			int age=sc.nextInt();
			if(age<18) {
				throw new InvalidAgeRegistrationException();
			}
			
			System.out.println("Enter your license number : ");
			sc.nextLine();
			String licenseNumber=sc.nextLine();
			if(licenseNumber.length()<8) {
				throw new InvalidLicenseNumberException();
			}
			
			System.out.println("Are you qualified in test(true/false) : ");
			boolean isDriveTestQualified=sc.nextBoolean();
			if(!isDriveTestQualified) {
				throw new DrivingTestNotQualifiedException();
			}
			
			System.out.println("Enter amount :");
			double amount=sc.nextDouble();
			if(amount<1500) {
				throw new InsufficientAmountException();
			}
			System.out.println("Registration Successful");
			
		}
		catch(InvalidAgeRegistrationException e) {
			System.out.println(e.getMessage());
		}
		
		catch(InvalidLicenseNumberException e) {
			System.out.println(e.getMessage());
		}
		catch(DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
		}
		catch(InsufficientAmountException e) {
			System.out.println(e.getMessage());
		}
		finally {
			sc.close();
		}
	}
}

class InvalidLicenseNumberException extends Exception{

	public InvalidLicenseNumberException() {
		super("Invalid License Number");
	}

}

class InvalidAgeRegistrationException extends Exception{

	public InvalidAgeRegistrationException() {
		super("Invalid Age ");
	}
	
}

class DrivingTestNotQualifiedException extends Exception{

	public DrivingTestNotQualifiedException() {
		super("Driving Test Is Not Qualified");
	}
	
}

class InsufficientAmountException extends Exception{

	public InsufficientAmountException() {
		super("Insufficient Amount");
	}
	
}
