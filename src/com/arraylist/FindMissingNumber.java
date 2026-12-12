package com.arraylist;

import java.util.ArrayList;

//Write a Java Program to Find the Missing numbers in a given arraylist
public class FindMissingNumber {

	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<>();
		
		list.add(1);
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(8);
        
        System.out.println("ArrayList: " + list);
        
        int min=list.get(0);
        int max=list.get(list.size()-1);
        
        for(int i=min;i<=max;i++) {
        	if(!list.contains(i)) {
        		System.out.println(i);
        	}
        }
	}
}
