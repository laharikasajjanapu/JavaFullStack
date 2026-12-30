package com.java8features;

import java.util.function.Function;

public class TestFunction {

	public static void main(String[] args) {
		
		Function<String,Integer> f1= s -> s.length();
		System.out.println(f1.apply("Java is Simple"));
		
		Function<Integer,Integer> f2= i -> i*i;
		System.out.println(f2.apply(20));

		Function<Integer,String> f3= i -> Integer.toString(i);
		System.out.println(f3.apply(123)  + 123);
		
		Function<String,String> f4= s -> s.toUpperCase();
		System.out.println(f4.apply("java"));
	}

}
