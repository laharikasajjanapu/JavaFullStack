package com.stringhandling;

public class StringMethods1 {

	public static void main(String[] args) {


		String str="Java Is simple";
		
//		Returns the char value at the specified index.
		System.out.println(str.charAt(0));
		
		
//		Returns the character (Unicode code point) at the specified index.
		System.out.println(str.codePointAt(1));
		
//		Returns the character (Unicode code point) before the specified index.
		System.out.println(str.codePointBefore(1));
		
//		If the index is 0 then iw will be -1 but -1 is not in range 0 to length-1
//		so we will get StringIndexOutOfBoundsException
		System.out.println(str.codePointBefore(0));
		

//		Returns the number of Unicode code points in the specified text range of this String 
		System.out.println(str.codePointCount(1, 6));
		
		

	}

}
