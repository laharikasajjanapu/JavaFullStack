package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo4 {

	public static void main(String[] args) {

		Collection<String> fruits=new ArrayList<String>();
		fruits.add("Banana");
		fruits.add("Apple");
		fruits.add("PineApple");
		fruits.add("Papaya");
		fruits.add("Grapes");
		
		
		Collection<String> vegetables=new ArrayList<String>();
		vegetables.add("Tomato");
		vegetables.add("Cabbage");
		vegetables.add("Banana");
		vegetables.add("Brinjal");
		vegetables.add("Spinach");

		Collection<String> combination=new ArrayList<String>();
		combination.addAll(fruits);
		combination.addAll(vegetables);
		
		combination.removeAll(vegetables);
		
		System.out.println(combination);
		
		fruits.retainAll(vegetables);
		fruits.removeAll(fruits);
		
//		remove(Object o):Removes the first occurrence of the specified element from this list, 
//		if it is present (optional operation).
		fruits.remove("Apple");
		System.out.println(fruits);
		
		combination.clear();
		System.out.println(combination);
		
	}

}
