package com.collectionsframework.map;

import java.util.IdentityHashMap;
import java.util.Map;

public class TestIdentityHashMapDemo1 {

	public static void main(String[] args) {
		
//		String s1="Java";
//		String s2="Java";
		
		String s1=new String("Java");
		String s2=new String("Java");
		
		Map<String,String> map=new IdentityHashMap<>();
		
		map.put(s1, "is simple");
		map.put(s2, "is very simple");
		
//		{Java=is very simple} for hash map with string literals also through new object
//		{Java=is very simple} for IdentityHashMap with string literals because of same address
		
//		{Java=is very simple, Java=is simple} for IdentityHashMap for String objects because of different addresses
		System.out.println(map);
		
	}
}
