package com.java8features;

import java.util.function.Consumer;

public class TestConsumer {

	public static void main(String[] args) {
		
		Consumer<Integer> c1= i -> {
			
			int a=100;
			System.out.println(a*i);
		};
		c1.accept(10);
		
		Consumer<String> c2 = s -> {
			System.out.println(s);
		};
		
		c2.accept("Java is simple");

	}

}
