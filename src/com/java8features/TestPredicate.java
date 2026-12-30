package com.java8features;

import java.util.function.Predicate;

//Predicate : Conditional checks
public class TestPredicate {

	public static void main(String[] args) {
		
		Predicate<Integer> p1= (i) -> i%2==0;
		System.out.println(p1.test(10));
		
		Predicate<String> p2= (s) -> s.length()>5;
		System.out.println(p2.test("Java is simple"));
		
		Predicate<Double> p3=(d) -> d>30000.00;
		System.out.println(p3.test(50000.00));
		
		Predicate<Float> p4= (f) -> f>55.3f;
		System.out.println(p4.test(50.1f));
		
		Predicate<Short> p5 = (sh) -> sh>20;
		System.out.println(p5.test((short) 25));
	}
}