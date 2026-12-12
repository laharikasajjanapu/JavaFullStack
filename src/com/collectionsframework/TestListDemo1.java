package com.collectionsframework;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestListDemo1 {

	public static void main(String[] args) {
		
		
//		List<Integer> l1=new ArrayList<>(); //Fail-Fast
		
		List<Integer> l1=new CopyOnWriteArrayList<>();//Fail-Safe
		
		l1.add(10);
		l1.add(30);
		l1.add(40);
		
		Iterator<Integer> itr=l1.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());//ConcurrentModificationException-->Fail-Fast
			l1.add(20);
		}
		System.out.println(l1);
	}

}
