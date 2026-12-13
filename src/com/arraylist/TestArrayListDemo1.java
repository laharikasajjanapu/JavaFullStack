package com.arraylist;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo1 {

	public static void main(String[] args) {
		
//		Constructs an empty list with an initial capacity of ten.
		List<Integer> al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(60);
		al.add(70);
		al.add(80);
		al.add(90);
		al.add(10);
		al.add(20);
		
		System.out.println(al);
		System.out.println(al.size());
		
		ArrayList l=new ArrayList(10);
		
//		Heterogeneous data can be allowed without generics but it may lead to poor performance.
		List l2=new ArrayList();
		
		l2.add(12);
		l2.add("mjhfd");
		l2.add(null);
		
		System.out.println(l2);
		
		
	}

}
