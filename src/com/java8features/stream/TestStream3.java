package com.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class TestStream3 {

	public static void main(String[] args) {
		
		List<String> s1=Arrays.asList("Laharika","Vennela","Abhigna","Vaishnavi","Ramya");
		s1.stream()
		.filter(i-> i.contains("l"))
		.forEach(System.out::println);
		
		System.out.println("---------------------------");
		List<Double> l=Arrays.asList(35000.00,35000.0,46000.00,60000.00,50000.0,31000.00);
		
		l.stream()
		.map(s-> s+10000)
		.sorted()
		.distinct()
		.limit(3)
		.forEach(System.out::println);
		

	}

}
