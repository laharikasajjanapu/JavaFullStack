package com.collectionsframework.map;

import java.util.Hashtable;
import java.util.Map;

public class TestHashTableDemo1 {

	public static void main(String[] args) {
		
		Map<String,String> map=new Hashtable<>();
		
		map.put("A", "Apple");
		map.put("B", "Ball");
		map.put("C", "Cat");
		map.put("D", "Dog");
		
//		NullPOinterException for two Scenarios in hashtable
//		map.put(null, "Doll");
//		map.put("E", null);

//		hashtable is synchronized like vector
		System.out.println(map);

	}

}

