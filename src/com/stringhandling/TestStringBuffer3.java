package com.stringhandling;

public class TestStringBuffer3 {

	public static void main(String[] args) {
		
		StringBuffer sb1=new StringBuffer();
		sb1.append("Laharika");
		System.out.println(sb1.capacity());//16
		
		StringBuffer sb2=new StringBuffer();
		sb2.append("Java");
		sb2.append("Laharika");
		sb2.append("Laharika");
		System.out.println(sb2.capacity());//34
		
		StringBuffer sb3=new StringBuffer("Java Full Stack");
		sb3.delete(9, 15);
		System.out.println(sb3);
		sb3.deleteCharAt(8);
		System.out.println(sb3);
		
		StringBuffer sb4=new StringBuffer();
		sb4.append("LaharikaLaharikaLaharikaLaharikaLaharika");
		sb4.ensureCapacity(10);
		System.out.println(sb4.capacity());//40
	}

}
