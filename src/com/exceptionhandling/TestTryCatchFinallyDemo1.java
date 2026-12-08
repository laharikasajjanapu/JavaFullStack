package com.exceptionhandling;

public class TestTryCatchFinallyDemo1 {

	public static void main(String[] args) {
		
		System.out.println("Main method started");
		
		try {
			System.out.println("try block");
//			System.out.println(10/0);//Arithmetic Exception
//			From java 17 java is following strict floating point if any number is divided by 0.0 then it is Infinity
//			System.out.println(10.0/0.0);//Infinity
			System.out.println(10.5/0.0);//Infinity
			System.out.println(10.5/0);//Infinity
//			System.out.println(0/0);//AE / zero
			System.out.println(0.0/0.0);//NaN (Not a Number)
			System.out.println(0/0.0);//NaN
			System.out.println(0.0/0);//NaN
			System.out.println(0/0);
//			JVM Shut Down
//			System.exit(0);
			System.out.println("try");
		}
		catch(Exception e) {
			System.out.println(e);
			System.out.println("catch block");
		}
		finally {
			System.out.println("finally block");
		}
		
		System.out.println("main method ended");
	}

}
