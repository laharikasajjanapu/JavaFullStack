package com.stringhandling;

import java.util.Arrays;
import java.util.Scanner;

//Check whether the given two Strings Anagram or not
//Silent= Listen
//Heart=earth
//race=care
public class Anagram {
	
	Anagram(){
		return;
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First String");
		String s1=sc.nextLine();
		
		System.out.println("Enter Another String");
		String s2=sc.nextLine();

		if(s1.length()!=s2.length()) {
			System.out.println("Given Strings are not anagram");
			return;
		}
		
		char[] ch1=s1.toCharArray();
		char[] ch2=s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1,ch2)) {
			System.out.println("Given Strings are Anagram");
		}
		else {
			System.out.println("Given Strings are not Anagram");
		}
		
		
	}

}
