package com.java8features;

@FunctionalInterface
interface In3{
	void welcome();
}

interface In4 extends In3{
	
}
public class TestJ8Demo4 {

	public static void main(String[] args) {
		In4 i = () -> {
			System.out.println("Welcome !!!");
		};
		
		i.welcome();
	}
	
}
