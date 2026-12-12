package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		
		List<Integer> list=new ArrayList<>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(15);
		list.add(25);
		int evenCount=0;
		int oddCount=0;
		
//		for(Integer i:list) {
//			if(i%2==0) {
//				evenCount++;
//			}
//			else {
//				oddCount++;
//			}
//		}
//		
		Iterator<Integer> itr=list.iterator();
		while(itr.hasNext()) {
			int c=(int) itr.next();
			if(c%2==0) {
				evenCount++;
			}
			else {
				oddCount++;
			}
			System.out.println(c);

		}
		
		System.out.println("Even Count : " + evenCount);
		System.out.println("Odd Count : " + oddCount);
	}

}
