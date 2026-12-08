package com.stringhandling;

public class Introduction2 {

	public static void main(String[] args) {


		String str1="abc";
		char data[]= {'a','b','c'};
		
		String str2=new String(data);
		
		int[] arr= {10,20,30};
		System.out.println(arr);//Address of object
		System.out.println(data);//But for Array of characters it returns String value
		
		System.out.println(str1);
		System.out.println(data);
		
		
//		String constructor initializes a newly created String object 
//		that represents empty sequence
		String s=new String();
		System.out.println(s);
		
		System.out.println(str1==str2);//false
		System.out.println(str1.equals(str2));//true
	}

}
