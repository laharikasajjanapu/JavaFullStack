package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeLists {

	public static void main(String[] args) {
		
		List<Integer> list1=new ArrayList<>();
		List<Integer> list2=new ArrayList<>();
		
		list1.add(1);
		list1.add(3);
		list1.add(5);
		
		list2.add(2);
		list2.add(4);
		list2.add(6);
		
		List<Integer> list3=new ArrayList<>();
		
		list3.addAll(list1);
		list3.addAll(list2);
		
		System.out.println(list3);
		
		Collections.sort(list3);
		
		System.out.println(list3);
	}

}
