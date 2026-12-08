package com.exceptionhandling;

import java.util.Scanner;

public class VoterRegistration{

	long voterId;
	String name;
	int age;
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		try {
			
			System.out.println("Enter Voter Id");
			long id=sc.nextLong();
			
			if(id<100000 || id >999999) {
				throw new ThrowInvalidVoterIdException("Invalid Id!! enter correct Id");
			}
			
			System.out.println("Enter name");
			sc.nextLine();
			String name=sc.nextLine();
			if(name.equals("null")){
				throw new NullPointerException("Invalid name !! please check");
			}
			
			System.out.println("Enter Age");
			int age=sc.nextInt();
			
			if(age<18) {
				throw new MinimumAgeException("Invalid Age!! enter correct age");
			}
			
			System.out.println("Vote Successfully Captured");
		}
		catch(ThrowInvalidVoterIdException e) {
			System.out.println(e.getMessage());
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		catch(MinimumAgeException e) {
			System.out.println(e.getMessage());
		}

		sc.close();
	}
}

class ThrowInvalidVoterIdException extends Exception{

	ThrowInvalidVoterIdException(String invalidVoterId) {
		super(invalidVoterId);
	}
	
	
}

class MinimumAgeException extends Exception{

	public MinimumAgeException(String invalidAge) {
		super(invalidAge);
	}
	
}
