package com.exceptionhandling;

public class TestUnChExceptionDemo3 {

	public static void main(String[] args) {
		
		try {
//			Unhandled exception type ClassNotFoundException
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(Exception e) {
			System.out.println(e.toString());
		}

		System.out.println("Main method started");
		int[] arr=new int[4];
		
		try {
			arr[0]=10;
			arr[1]=20;
			arr[2]=30;
			arr[3]=40;
			arr[4]=50;
		}
		catch(IndexOutOfBoundsException e) {
			System.out.println(e.toString());//ArrayIndexOfOutOfBoundsException
		}
		
		for(int a:arr) {
			System.out.println(a);
		}
		
	}

}
