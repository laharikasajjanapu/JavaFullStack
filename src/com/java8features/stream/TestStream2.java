package com.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

public class TestStream2 {

	public static void main(String[] args) {
		
		List<String> l=Arrays.asList("Rohit","Charan","Rahul","Virat","Diwakar","Srikanth","Likith");
		
		List<String> l1=l.stream()
				.filter(s -> s.contains("t"))
				.sorted()
				.limit(2)
				.collect(Collectors.toList());
		
		l1.forEach(System.out::println);

	}

}
