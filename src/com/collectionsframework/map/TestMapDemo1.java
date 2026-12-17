package com.collectionsframework.map;

import java.util.HashMap;
import java.util.Map;

public class TestMapDemo1 {

	public static void main(String[] args) {
		
		Map<String,String> states=new HashMap<>();

		states.put("AP", "Andhra Pradesh");
		
//		Whenever the key is duplicated,the old value is replaced by new value
		states.put("AP", "Amaravathi");
		
		states.put("TS", "Telangana");
		states.put("KA", "Karnataka");
		states.put("TN", "Tamil Nadu");
		states.put("MH", "Maharashtra");
		states.put("GJ", "Gujarat");
		states.put("RJ", "Rajasthan");
		states.put("UP", "Uttar Pradesh");
		states.put("MP", "Madhya Pradesh");
		states.put(null, "Goa");
		states.put(null, "Bhuvaneshwar"); //Bhuvaneshwar updated
		states.put("AB", null);
		states.put("CD", null);
		
//		Returns the previous value associated with key , or null if there was no mapping for key
		System.out.println(states.put("KL", "Kerala"));//null
		
		System.out.println(states.put("TS", "Hyderabad"));//Telangana
		
//		Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key.
		System.out.println(states.get("TS")); //Hyderabad
		
//		Returns true if this map contains a mapping for the specified key. 
		System.out.println(states.containsKey("KA")); //true
		
//		Returns true if this map maps one or more keys to the specified value. 
		System.out.println(states.containsValue("Maharashtra")); //true
		System.out.println(states.containsValue("Bhuvaneshwar")); //true
		System.out.println(states.containsValue("Goa")); //false
		
//		Returns a Set view of the keys contained in this map.
		System.out.println(states.keySet());
		
//		Returns a Collection view of the values contained in this map.
		System.out.println(states.values());
		
		System.out.println(states);
		
	}

}
