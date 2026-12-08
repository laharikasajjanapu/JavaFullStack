package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		
		Collection<String> days=new ArrayList<>();
		if(days.isEmpty()) {
			days.add("Monday");
			days.add("Tuesday");
			days.add("Wednesday");
			days.add("Thursday");
			days.add("Friday");
			days.add("Saturday");
			days.add("Sunday");
		}
		
		System.out.println(days);
		
		
		for(String day:days) {
			System.out.println(day);
		}
		
		System.out.println("-----------------------------------");
		
		Iterator<String> itr=days.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
