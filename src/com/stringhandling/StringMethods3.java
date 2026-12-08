package com.stringhandling;

import java.util.Scanner;

public class StringMethods3 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter username");
		String username=sc.next();
		
		System.out.println("Enter Password");
		String password=sc.next();
		
		if(username.equalsIgnoreCase("admin")&& password.equals("Admin@123")) {
			System.out.println("Welcome to Home Page");
		}
		
		else {
			System.out.println("Something went wrong or invalid credentials");
		}
		
		String[] names= {"J2SE","J2EE","Spring","Spring Boot","jdbc"};
		
//		startsWith(String prefix) : Tests if this string starts with the specified prefix.
//		toLowerCase()  : Converts all of the characters in this String to lower case using the rules of the default locale.
//		Method Chaining: calling two methods in single statement
		for(String name:names) {
			if(name.toLowerCase().startsWith("j")) {
				System.out.println(name);
			}
		}
		sc.close();

	}

}
