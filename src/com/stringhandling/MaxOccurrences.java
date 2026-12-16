package com.stringhandling;

import java.util.Scanner;

//Display Maximum Occurrences in a String 
public class MaxOccurrences {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.nextLine();
		int[] arr=new int[127];
		for(int i=0;i<str.length();i++) {
			arr[str.charAt(i)]=arr[str.charAt(i)] + 1;
		}
		
		int max=-1;
		char maxChar=' ';
		
		for(int i=0;i<str.length();i++) {
			if(arr[str.charAt(i)] > max) {
				max=arr[str.charAt(i)];
				maxChar=str.charAt(i);
			}
		}
		
		System.out.println(max);
		System.out.println(maxChar);
		
		sc.close();
	}

}
