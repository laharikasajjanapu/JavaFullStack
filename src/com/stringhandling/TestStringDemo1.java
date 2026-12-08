package com.stringhandling;

public class TestStringDemo1 {

	public static void main(String[] args) {
		
		String s1="Java";
		String s2="Java";
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));

	}

}
