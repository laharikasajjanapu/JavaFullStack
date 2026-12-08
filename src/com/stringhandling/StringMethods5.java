package com.stringhandling;

public class StringMethods5 {

	public static void main(String[] args) {
		
		String str="Java is Simple in vcube in Jntuh";
		
//		Returns the index within this string of the first occurrence of the specified character.
		System.out.println(str.indexOf('i'));
		
//		indexOf(String str, int fromIndex)  :  Returns the index within this string of the first occurrence of the specified substring,
//		starting at the specified index.
		
//		If I want 2nd occurence of i in String 
		System.out.println(str.indexOf('i',str.indexOf('i')+1));
		
//		Returns a canonical representation for the string object.
//		Whenever we want to convert the content from heap to SCP
//		To transfer heap memory to SCP memory
		
		String str1=str.intern();
		
		System.out.println(str1);
		
		String str2="Java is Simple";
		
		System.out.println(str2.length());
		
		System.out.println(str2.intern());

	}

}
