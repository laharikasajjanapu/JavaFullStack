package com.collectionsframework.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo2 {

	public static void main(String[] args) {
		
		Map<String,String> states=new HashMap<>();
		
		states.put("TS", "Telangana");
		states.put("KA", "Karnataka");
		states.put("TN", "Tamil Nadu");
		states.put("MH", "Maharashtra");
		
		Set<Entry<String,String>> entries=states.entrySet();
		
		System.out.println(entries);
		
		for(Entry<String,String> entry:entries) {
			System.out.println(entry.getKey()  + "--> " + entry.getValue());
		}

	}

}
