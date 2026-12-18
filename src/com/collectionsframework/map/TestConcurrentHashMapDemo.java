package com.collectionsframework.map;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TestConcurrentHashMapDemo {

	public static void main(String[] args) {
		
		Map<String,String> states=new ConcurrentHashMap<>();
		
		states.put("TS", "Telangana");
		states.put("KA", "Karnataka");
		states.put("TN", "Tamil Nadu");
		states.put("GJ", "Gujarat");
		
		Set<Entry<String,String>> entries=states.entrySet();
		
//		ConcurrentModificationException for HashMap and Hashtable which is fail-fast behaviour
//		But for ConcurrentHashMap it can add the data in middle
		for(Entry<String,String> entry:entries) {
			System.out.println(entry.getKey() + "--> " + entry.getValue());
			states.put("AP", "Andhra Pradesh");
		}
	}

}
