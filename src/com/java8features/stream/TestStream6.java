package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream6 {

	public static void main(String[] args) {
		
		List<List<String>> nestedList=Arrays.asList(Arrays.asList("a","b"),Arrays.asList("c","d"),Arrays.asList("e","f"));
		
		List<String> flatList=nestedList.stream()
				.flatMap(List::stream)
				.collect(Collectors.toList());
		flatList.stream().forEach(System.out::println);

	}

}
