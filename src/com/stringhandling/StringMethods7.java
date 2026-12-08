package com.stringhandling;

import java.util.Scanner;

public class StringMethods7 {

	public static void main(String[] args) {
		
		String str="Java is simple";
		
//		Returns a string resulting from replacing all occurrences of oldChar in this string with newChar.
		str=str.replace('i', 'e');
		System.out.println(str);
		
//		replace(charSequence target,charSequence replacement):
//		Replaces each substring of this string that matches the literal target sequence with the specified literal replacement sequence. 
		str=str.replace("Java", "Spring Boot");
		System.out.println(str);
		
		String str2="Java 50090 Hyd 123";
		str2=str2.replaceAll("\\d","X");
		System.out.println(str2);
		
		String str3="AMBCDadg123C";
		str3=str3.replaceAll("\\D", "S");
		System.out.println(str3);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Pan Number");
		String pan=sc.next();
		boolean panStatus=pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}");
		if(panStatus) {
			System.out.println("Pan Number Verified");
		}
		else {
			System.out.println("Please enter valid number");
		}
		sc.close();
	}

}
