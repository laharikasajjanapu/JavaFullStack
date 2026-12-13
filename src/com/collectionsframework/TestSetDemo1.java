package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo1 {

	public static void main(String[] args) {
		
//		Constructs a new, empty set; the backing HashMap instance has default initial capacity (16) and load factor (0.75).
//		Set<Integer> s=new HashSet<>();
		
//		We can also create set with load factor and capacity
		
//		In modern Java implementations, HashMap uses a power-of-two table capacity.
//		So the requested capacity 10 is rounded up to 16.
//		Threshold= 16*0.5=8
		Set<Integer> s1=new HashSet<>(3,0.5F); 
		s1.add(10); //10
		s1.add(33); //1
		s1.add(26); //10
		s1.add(16); //0
		s1.add(5); //5
		s1.add(8); //8
		s1.add(20); //8
		s1.add(13); //8
		s1.add(77); //8
		s1.add(77); //8
		s1.add(77); //8
		
		System.out.println(s1);// 16 33 5 8 10 26

	}

}
