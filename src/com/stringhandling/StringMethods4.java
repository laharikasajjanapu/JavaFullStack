package com.stringhandling;

import java.util.Scanner;

public class StringMethods4 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.next();
		
//		toCharArray()  :  Converts this string to a new character array.
		char[] ch=str.toCharArray();
		
		for(int i=ch.length-1;i>=0;i--) {
			System.out.print(ch[i]);
		}
		System.out.println();
		
		System.out.println("----------getBytes()---------");
		
		
//		Encodes this String into a sequence of bytes using the platform's default charset,
//		storing the result into a new byte array.
		byte[] bytes=str.getBytes();
		
		for(int i=0;i<bytes.length;i++) {
			System.out.println((char)bytes[i]);
		}
		for(int i=bytes.length-1;i>=0;i--) {
			System.out.println((char)bytes[i]);
		}
		
	}
}
