package com.stringhandling;

public class StringMethods6 {

	public static void main(String[] args) {
		
		String s1="";
		String s2=new String();
		String s3=null;
		String s4=" ";
		
//		isEmpty() : Returns true if, and only if, length() is 0
//		isBlank() : Returns true if the string is empty or contains only white space codepoints, otherwise false.
		System.out.println(s1.isEmpty());//true	
		System.out.println(s1.isBlank());//true
		
		System.out.println(s2.isEmpty());//true
		System.out.println(s2.isBlank());//true
		
//		System.out.println(s3.isEmpty());//NullPointerException
//		System.out.println(s3.isBlank());//NullPointerException
		
		System.out.println(s4.isEmpty());//false
		System.out.println(s4.isBlank());//true
		
		
//		Returns a new String composed of copies of the CharSequence elements 
//		joined together with a copy of the specified delimiter .
//		join(CharSequence delimiter, CharSequence... elements)
		String str=String.join("-","Java","is","Simple");
		System.out.println(str);
		
//		WAP to split the joined words and count them 
//		split(String regex)  : Splits this string around matches of the given regular expression.

		String str2="Good morning everyone";
		String[] words=str2.split("\\s");
		int count=0;
		for(String word:words) {
			count++;
			System.out.print(word + "");
		}
		System.out.println();
		System.out.println("Count of all the worlds" + count);
		String str3="Good Evening everyone";
		
		String[] words2=str3.split("\\s", 2);
		for(String word:words2) {
			System.out.println(word);
		}
		
	}

}
