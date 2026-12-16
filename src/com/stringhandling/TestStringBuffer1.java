package com.stringhandling;

public class TestStringBuffer1 {

	public static void main(String[] args) {
		
		
		System.out.println("Main method Started ");
		StringBuffer sb=new StringBuffer("Laharika");
		System.out.println(sb);
		
//		Type mismatch: cannot convert from String to StringBuffer
//		StringBuffer sb1="Java Full Stack";
//		System.out.println(sb1);
		
		String s1="Java";
		s1.concat("Full Stack");
		System.out.println(s1); //Java
		
//		StringBuffer & StringBuilder both are mutable 
//		If our requirement is synchronization related functionalities then use StringBuffer
//		StringBuffer methods are synchronized
		
//		If our requirement is working with multiple threads parallelly then use StringBuilder for better performance
//		StringBuilder methods are not synchronized
		StringBuffer sb1=new StringBuffer("Spring");
		sb1.append("Boot");
		
		System.out.println(sb1);
		
	}

}
