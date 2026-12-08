package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		
		Collection<Character> c1=new ArrayList<>();
		c1.add('b');
		c1.add('a');
		
		Collection<Character> c2=new ArrayList<>();
		c2.add('a');
		c2.add('b');
		
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		System.out.println(c1.equals(c2));//false
		
		Collection<String> s1=new ArrayList<>();
		s1.add("Java");
		s1.add("Programming");
		
		Collection<String> s2=new ArrayList<>();
		s2.add("Programming");
		s2.add("Java");
		
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.equals(s2));
		
		Collection<Integer> i1=new ArrayList<>();
		i1.add(10);
		i1.add(20);
		
		Collection<Integer> i2=new ArrayList<>();
		i2.add(20);
		i2.add(10);
		
		System.out.println(i1.hashCode());
		System.out.println(i2.hashCode());
		System.out.println(i1.equals(i2));
	}

}
