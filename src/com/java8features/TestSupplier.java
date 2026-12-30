package com.java8features;

import java.util.function.Supplier;

public class TestSupplier {

	public static void main(String[] args) {
		
		Supplier<String> s= () -> {
			String otp="";
			for(int i=1;i<=6;i++) {
				otp=otp+(int) (Math.random()*10);
			}
			
			return otp;
		};
		
		System.out.println(s.get());
		
		Supplier<String> s1 = () ->{
			String s2="Java";
			String s3=" Is Simple";
			return s2+s3;
		};
		
		System.out.println(s1.get());

	}

}
