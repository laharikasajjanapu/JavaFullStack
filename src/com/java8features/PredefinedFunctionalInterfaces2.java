package com.java8features;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.IntPredicate;

public class PredefinedFunctionalInterfaces2 {

	public static void main(String[] args) {
		
		BiPredicate<Integer,Integer> bp=(i,i1) -> i*i1%2==0;
		System.out.println(bp.test(3, 7));
		System.out.println(bp.test(8, 7));
		
		BiPredicate<String,String> bp1=(fn,ln) -> fn.length() + ln.length() >= 15;
		System.out.println(bp1.test("Sajjanapu Laharika", "SL"));
		
		BiFunction<Integer,Integer,Integer> bf1= (i,i1) -> i*i1;
		System.out.println(bf1.apply(5, 8));
		
		BiFunction<String,String,String> bf2=(s,s1) -> s.toUpperCase().concat(s1.toUpperCase());
		System.out.println(bf2.apply("Laharika", "Sajjanpu"));

		BiConsumer<Integer,Integer> bc1=(a,b) -> {
			int product=a*b;
			System.out.println(product);
		};
		
		bc1.accept(10, 100);
		
		IntPredicate i=(i1) -> i1*i1%2==0;
		System.out.println(i.test(4));
	}

}
