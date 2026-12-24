package com.java8features;

interface In4{
	int sqr(int i);
}
public class TestJ8Demo3 {

	public static void main(String[] args) {

//		In4 i = n -> n*n;
		
//		[OR]
				
		In4 i = (n) -> {
			int mul= n*n;
			return mul;
		};
		
		
		System.out.println(i.sqr(10));
	}

}
