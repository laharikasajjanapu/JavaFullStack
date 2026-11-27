package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExceptionDemo1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		try{
			System.out.println("Enter a number : ");
			int a=sc.nextInt();
			
			System.out.println("Enter a number : ");
			int b=sc.nextInt();
			
			System.out.println("In try");
			System.out.println(a/b);
		
		}
		catch(InputMismatchException | ArithmeticException i) {
			System.out.println("Something went wrong please give proper input");
			System.out.println(i);
		}
	
		
		
		System.out.println("Hello guys have a good day");
		System.out.println("Hello guys have a good day");
		System.out.println("Hello guys have a good day");
		System.out.println("Hello guys have a good day");
		
		System.out.println("Main Method ended");
		sc.close();
	}

}
