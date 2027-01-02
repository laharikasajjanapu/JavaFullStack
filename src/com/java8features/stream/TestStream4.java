package com.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class TestStream4 {

	public static void main(String[] args) {
		
		List<String> l=Arrays.asList("Rohit","Charan","Rahul","Virat","Diwakar","Srikanth","Likith");
		
		l.stream()
		.map(s->s.concat("-Vcube"))
		.filter(i-> i.contains("i"))
		.forEach(System.out::println);

		System.out.println("-----------------");
		
		l.stream()
		.map(String::toUpperCase)
		.filter(s->s.contains("R"))
		.forEach(System.out::println);
	}

}
