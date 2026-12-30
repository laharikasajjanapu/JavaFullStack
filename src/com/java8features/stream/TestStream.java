package com.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class TestStream {

	public static void main(String[] args) {
		
		List<Integer> l=Arrays.asList(12,3,4,78,9,10);
		
		List<Integer> l1=l.stream().filter(i -> i%2==0).toList();
		
		System.out.println(l1);
	}
}
