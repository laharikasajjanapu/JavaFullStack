package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestTryCatchNestedBlocksDemo1 {

	public static void main(String[] args) throws IOException {
		
//		Unhandled exception type IOException
		File f=new File("D:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Laharika.txt");
//		Unhandled exception type IOException
		try {
			boolean status=f.createNewFile();
			
			if(status) 
				System.out.println("file created successfully");
			else
				System.out.println("Something went wrong");
				
			
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
		method3();
		method2();
		try {
			System.out.print("A");
			
			try {
				System.out.print("B");
				int a=10/0;
				System.out.print("C");
			}
			catch(NullPointerException e) {
				System.out.print("D");
			}
			
			System.out.print("E");
		}
		catch(ArithmeticException e) {
			System.out.print("F");
		}
		
		System.out.print("G");
		
	}
	
	public static void method2() {
		try {
			try {
				System.out.print("A");
				throw new NullPointerException();
			}
			catch(ArithmeticException e) {
				System.out.print("B");
			}
			finally {
				System.out.print("C");
			}
		}
		catch(NullPointerException ne) {
			System.out.print("D");
		}
		finally {
			System.out.print("E");
		}
		
		
	}
	
	public static void method3() {
		
		try {
			System.out.println("A");
			try {
				System.out.println("B");
				int x=10/0;
			}
			catch(Exception e) {
				System.out.println("C");
//				catches the arithmetic exception of try block and e consist of same exception
				throw e;
			}
			finally {
				System.out.println("D");
			}
			System.out.println("E");
		}
		catch(ArithmeticException e) {
			System.out.println("F");
		}
		finally {
			System.out.println("G");
		}
	}
	
	

}
//ABCDG
