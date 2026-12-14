package com.stringhandling;

import java.util.Scanner;

//Find vowels and consonants from a string
public class FindVowelsAndConsonants {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str=sc.nextLine().toLowerCase();
		
		int vowCount=0;
		int consCount=0;
		int digitCount=0;
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' 
					|| str.charAt(i)=='o'|| str.charAt(i)=='u') {
				vowCount++;
			}
			else {
				consCount++;
			}
		}
		System.out.println(vowCount);
		System.out.println(consCount);
		
//		{{OR}}
		
		char[] ch=str.toCharArray();
		for(char c:ch) {
			if(c>='a' && c<='z') {
				if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
					vowCount++;
				}
				else {
					consCount++;
				}
			}
			else if(Character.isDigit(c)) {
				digitCount++;
			}
			
		}
		
		System.out.println(vowCount);
		System.out.println(consCount);
		System.out.println(digitCount);
		
		sc.close();

	}

}
