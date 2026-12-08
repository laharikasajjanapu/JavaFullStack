package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExceptionDemo2 {

	public static void main(String[] args) {
		
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number");
			int a=sc.nextInt();
			
			System.out.println("Enter b number");
			int b=sc.nextInt();
			
			int c=a/b;
			
			System.out.println("Enter a name");
			sc.nextLine();
			String name=sc.nextLine();
			System.out.println(name.charAt(c));
			
			sc.close();
			
		}
		
//		The exception StringIndexOutOfBoundsException is already caught by the alternative Exception -> | Exception
//		We can write multi-catch block using | with one reference variable
//		we can use the reference variable without creating object for Exception
		
//		catch(ArithmeticException | StringIndexOutOfBoundsException | InputMismatchException e) {
//			System.out.println(e);
//		}
		
//		Or We can write multiple catch blocks 
		
		catch(ArithmeticException ae) {
			System.out.println(ae);
		}
		
		catch(StringIndexOutOfBoundsException se) {
			System.out.println(se);
		}
		
		catch(InputMismatchException i) {
			System.out.println(i);
		}
		
	}

}
