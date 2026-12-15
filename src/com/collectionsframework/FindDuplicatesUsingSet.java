package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

//Using Set interface find the duplicate values 
public class FindDuplicatesUsingSet {

	public static void main(String[] args) {
		
		Set<Integer> s=new HashSet<>();

		int [] a= {10,20,30,10,40,50,20,60,40};
		int count=0;
		for(int i:a) {
			if(!s.add(i)) {
				System.out.println(i);
				count++;
			}
		}
		
		System.out.println(count);
		
	}

}
