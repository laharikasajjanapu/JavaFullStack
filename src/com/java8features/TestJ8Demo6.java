package com.java8features;

interface In6{
	void show();
}
class Test1{
	
	void method1() {
		System.out.println("method1 called");
	}
}
public class TestJ8Demo6 {

	public static void main(String[] args) {
		
		
//		Anonymous Inner class extends Test1
		Test1 t1=new Test1() {
			
			@Override
			void method1() {
				System.out.println("Overidden Method called");
			}
		};
		
//		Anonymous Inner class implements In7
		
		In6 i=new In6() {

			@Override
			public void show() {
				System.out.println("Show method called ");	
			}		
			
		};
		
		System.out.println("------------------------");
		
//		Lambda Expression
		
		In6 i1= () -> System.out.println("show method concised lambda expression");
		i1.show();
		
		System.out.println("---------------------------------");
		i.show();
		
		Test1 t=new Test1();
		t.method1();
		t1.method1();
				
	}
	
}
