package com.stringhandling;

public class StringMethods8 {

	public static void main(String[] args) {
		String str="  Java Is Simple		";
		System.out.println(str);
		
//		All leading and trailing space removed
		str=str.trim();
		System.out.println(str);

		String str1="Hyderabad";
		
//		Returns a string that is a substring of this string
		System.out.println(str1.substring(0, 3)); //Hyd
		
//		Returns a character sequence that is a subsequence of this sequence.
		System.out.println(str1.subSequence(0, 3)); //Hyd
		
		int i=100;
		
//		Returns the string representation of the int argument
		String i1=String.valueOf(i);
		
		System.out.println(100+i1); //100100
		
//		String to Integer Conversion
//		int i3=Integer.parseInt(str1); //NumberFormatException
		
		int i4=Integer.parseInt(i1);
		System.out.println(i4);
		
//		String to Long Conversion
		
		String ph="234567898765";
		long phl=Long.parseLong(ph);
		System.out.println(phl);
	}

}
