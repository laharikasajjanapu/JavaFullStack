package com.collectionsframework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		
		ArrayList<String> days=new ArrayList<>();

		System.out.println("Main method");
		days.add("Monday");
		days.add("Tuesday");
		days.add("Wednesday");
		days.add("Thursday");
		days.add("Friday");
		days.add("Saturday");
		
		for(int i=0;i<days.size();i++) {
			days.add("Sunday");
			System.out.println(days.get(i));
		}
//		Iterator works for collections and set because it is Universal cursor
		
//		Iterator<String> itr=days.iterator();
//		
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
//		
////		Returns a view of the portion of this list between the specified fromIndex, inclusive,
////		and toIndex, exclusive.
//		List<String> subDays=days.subList(3, 6);
//		
//		System.out.println(subDays);
//		
//		subDays.add("Sunday");
//		
////		ListIterator works for List Only 
//		
//		ListIterator<String> list=days.listIterator();
//		
//		while(list.hasNext()) {
//			System.out.println(list.next());
//		}
//		
//		System.out.println("-------------------------");
//		
//		while(list.hasPrevious()) {
//			System.out.println(list.previous());
//		}
//		
////		Sorts this list according to the order induced by the specified Comparator.
//		days.sort(Comparator.naturalOrder());
//
//		System.out.println("-----Sorted-----");
//		System.out.println(days);
//		
	}

}
