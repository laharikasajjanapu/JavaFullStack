package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;

public class TestMapDemo1 {

	public static void main(String[] args) {
		
//		Constructs an empty HashMap with the default initial capacity (16) and the default load factor (0.75).
		Map<Integer,String> map=new HashMap<>();
		
		map.put(7, "MSD");
		map.put(18, "Virat");
		map.put(45, "Rohit");
		map.put(1, "K L Rahul");
		map.put(8, "Jadeja");
		map.put(77, "Gill");
		
		System.out.println(map);
	}

}
