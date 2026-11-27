package com.exceptionhandling;

public class TestUnChExceptionDemo4 {

	public static void main(String[] args) {
		String s1="Java";
		System.out.println(s1.length());//4
		try {
		String s4=null;
//		null . dot any operation is NullPointerException
		System.out.println(s4.length());//NullPointerException
		
		}
		catch(Exception e) {
			System.out.println("in catch");
			
//			It gives Description
			System.err.println(e.getMessage());
			
//			It gives Name + Description + Location
			e.printStackTrace();
			
//			It gives Name and Description
			System.err.println(e.toString());
			
//			It gives Name and Description
			System.err.println(e);
		}
		
		String s2="Laharika";
		System.out.println(s2.charAt(4));//r
		
		String s3="null";
		System.out.println(s3.length());//4
	}

}
