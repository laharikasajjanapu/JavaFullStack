package com.collectionsframework;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

public class TestSortedDemo1 {

	public static void main(String[] args) {
		
//		SortedSet<Integer> ss=new TreeSet<>(Comparator.reverseOrder());
		SortedSet<Integer> ss=new TreeSet<>();
		
		ss.add(10);
		ss.add(9);
		ss.add(11);
		ss.add(12);
		ss.add(17);
		
		System.out.println(ss);
//		Returns the first (lowest) element currently in this set.
		System.out.println(ss.first());
		
//		Returns the last (highest) element currently in this set
		System.out.println(ss.last());
		
//		Returns a view of the portion of this set whose elements are strictly less than toElement . 
		System.out.println(ss.headSet(11));
		
//		Returns a view of the portion of this set whose elements are greater than or equal to fromElement .
		System.out.println(ss.tailSet(11));
		
//		Returns a view of the portion of this set whose elements range from fromElement , inclusive, to toElement , exclusive.
		System.out.println(ss.subSet(10,13));
		
	}

}
