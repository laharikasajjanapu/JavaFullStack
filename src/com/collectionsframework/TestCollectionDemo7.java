package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l = new ArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(50);
		
		int oddcount=0;
		int evencount=0;
		
		Iterator<Integer> itr = l.iterator();
		
		while(itr.hasNext()) {
			if(itr.next()%2!=0) {
				oddcount++;
			}
			else {
				evencount++;
			}
			
		}
		
		System.out.println(evencount);
		System.out.println(oddcount);

	}

}
