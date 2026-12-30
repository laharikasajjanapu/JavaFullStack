package com.java8features;
import java.util.function.Function;

public class TestFunctionMethods {

	public static void main(String[] args) {
		
		Function<Integer,Integer> f1= (i) -> i*i*i;
		Function<Integer,Integer> f2= (i) -> i+i;
		Function<Integer,Integer> f3= f1.andThen(f2);
		
		System.out.println(f3.apply(3));
		
		Function<Integer,Integer> f4= (i) -> i*i*i;
		Function<Integer,Integer> f5= (i) -> i+i;
		Function<Integer,Integer> f6= f4.compose(f5);
		
		System.out.println(f6.apply(3));
	}
}
