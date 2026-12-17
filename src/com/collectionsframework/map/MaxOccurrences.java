package com.collectionsframework.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class MaxOccurrences {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String str=sc.nextLine();
		
		Map<Character,Integer> map=new HashMap<>();
		
		char[] ch=str.toCharArray();
		
		for(char c:ch) {
			
//			Ignore empty spaces
			if(c != ' ') {
				if(map.containsKey(c)) {
					map.put(c, map.get(c) + 1);
				}
				else {
					map.put(c, 1);
				}
			}
		}
		
		int max=0;
		char maxChar=' ';
		
		Set<Entry<Character,Integer>> entries=map.entrySet();
		
		for(Entry<Character,Integer> entry:entries) {
			if(entry.getValue()>max) {
				max=entry.getValue();
				maxChar=entry.getKey();
			}
		}
		
		System.out.println("Maximum Occurrences         : " + max);
		System.out.println("Maximum Occurred Character  : "+maxChar);
		sc.close();

	}

}
