package com.stringhandling;

public class StringMethods2 {

	public static void main(String[] args) {

		String s1="Abhi";
		String s2="Abhi";
		
//		Compares two strings lexicographically
		System.out.println(s1.compareTo(s2));//0
		
		String s3="Java Programming";
		String s4="Java";
		
		System.out.println(s3.compareTo(s4));//12
		
		String s5="Java";
		String s6="Java Programming";
		
		System.out.println(s5.compareTo(s6));//-12
		
		String s7="Java";
		String s8="java";
		System.out.println(s7.compareTo(s8));//-32
		
		
//		Compares two strings lexicographically, ignoring case differences
		System.out.println(s7.compareToIgnoreCase(s8));//true
		
		System.out.println(s7.concat(s8));//Javajava
		System.out.println(s7+s8);//Javajava
		
		
//		contentEquals(CharSequence cs) :Compares this string to the specified CharSequence.
		String s9="Spring";
		System.out.println(s9.contentEquals(s8));//false
		
		String s10="Spring";
		System.out.println(s9.equals(s10));//true
		System.out.println(s9.equalsIgnoreCase("SPRing"));//true
		
		char[] ch= {'J','A','V','A'};
		System.out.println(ch);//JAVA
		
		
//		copyValueOf(char ch) : Returns the string representation of the char argument
		String s11=String.copyValueOf(ch);//JAVA
		System.out.println(s11);
		
//		copyValueOf(char[] data, int offset, int count) : Equivalent to valueOf(char[], int, int).
		char[] ch1= {'J','A','V','A','I','S','S','I','M','P','L','E'};
		String s12=String.copyValueOf(ch1,0,7);//JAVAISS  from index 0 to 6 characters
		System.out.println(s12);
		
		
//		Returns true if and only if this string contains the specified sequence of char values.
		System.out.println(s10.contains("pr"));//true

		String str="Java is Simple";
		char[] ch2=new char[10];
		
		str.getChars(8, 14, ch1, 0);
		
	}

}

