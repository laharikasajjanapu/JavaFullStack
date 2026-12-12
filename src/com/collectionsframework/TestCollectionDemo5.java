package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		
		List<Integer> numbers=new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(0, 1);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(4, 20);
		
//		remove(int index):Removes the element at the specified position in this list (optional operation).
		numbers.remove(Integer.valueOf(10));
		
		numbers.set(5, 60);
//		numbers.set(6, 60); //IndexOutOfBoundsException
		
		System.out.println(numbers);
		
		for(int i=0;i<numbers.size();i++) {
			System.out.println(numbers.get(i));
		}
		
		for(int n:numbers) {
			System.out.println(n);
		}
		
		List<Integer> number=new ArrayList<>();
//		number.add(1,10);
		
//		IndexOutOfBoundsException : We cannot add directly with index 1 but not 0
		System.out.println(number);
		   
	}

}
