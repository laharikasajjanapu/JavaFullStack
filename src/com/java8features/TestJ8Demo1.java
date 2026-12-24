package com.java8features;

@FunctionalInterface
interface In1{
	public abstract void hello();

}

//class Test implements In1{
//
//	@Override
//	public void hello() {
//		System.out.println("Hello");
//		
//	}
//	
//}

public class TestJ8Demo1 {

	public static void main(String[] args) {

//		In1 i=new Test();
		In1 i  = () -> System.out.println("Hello");
		i.hello();
	}

}
