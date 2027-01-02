package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TestStream5 {

	public static void main(String[] args) {
		
		List<Integer> numbers=Arrays.asList(1,2,3,4,5,6);
		
		int sum=numbers.stream()
				.filter(n -> n%2==0)
				.map(n -> n*n)
				.reduce(0, Integer::sum);
		
		System.out.println(sum);
		
		long count=Stream.of("apple","banana","cherry","papaya")
				.filter(s->s.contains("a"))
				.count();
		
		System.out.println(count);
		
	}
}
