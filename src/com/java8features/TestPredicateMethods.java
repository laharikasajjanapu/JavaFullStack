package com.java8features;
import java.util.function.Predicate;


//Predicate chaining
public class TestPredicateMethods {

	public static void main(String[] args) {
		
		String[] names= {"Surya Vamshi","Gill","Kohili Virath","Hardhik","Srikant"};
		
		Predicate<String> p1= (s) -> s.startsWith("S");
		Predicate<String> p2= (s) -> s.contains("l");
		Predicate<String> p3= (s) -> s.endsWith("t");
		Predicate<String> p4= p1.or(p2).and(p3);
		
		for(String name:names) {
			if(p4.test(name)) {
				System.out.println(name);
			}
		}
		
		System.out.println("---------------------");
		
		Predicate<String> p6=Predicate.isEqual("Laharika");
		
		System.out.println(p6.test("Laharika"));
		
		
		System.out.println("--------------------");
		
		Predicate<String> p5=p1.and(p3).negate();
		
		for(String name:names) {
			if(p5.test(name)) {
				System.out.println(name);
			}
		}

	}

}
