package com.collectionsframework;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TestNavigableSetDemo1 {

	public static void main(String[] args) {
		
		NavigableSet<Integer> ns=new TreeSet<>();
		
		ns.add(100);
		ns.add(200);
		ns.add(400);
		ns.add(4000);
		ns.add(300);
		ns.add(500);
		
//		Returns the least element in this set greater than or equal to the given element, or null if there is no such element.
		System.out.println(ns.ceiling(450)); //500
		System.out.println(ns.ceiling(4001));//null
		
//		Returns the greatest element in this set less than or equal to the given element, or null if there is no such element.
		System.out.println(ns.floor(600));//500
		System.out.println(ns.floor(99));//null
		
		System.out.println(ns);
		
//		Returns a reverse order view of the elements contained in this set. 
		System.out.println(ns.descendingSet());
		
		
//		Retrieves and removes the first (lowest) element, or returns null if this set is empty (optional operation).
		System.out.println(ns.pollFirst());
		
//		Retrieves and removes the last (highest) element, or returns null if this set is empty (optional operation).
		System.out.println(ns.pollLast());
		System.out.println(ns);
		

	}

}
