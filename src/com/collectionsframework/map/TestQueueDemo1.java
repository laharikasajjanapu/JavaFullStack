package com.collectionsframework.map;

import java.util.LinkedList;
import java.util.Queue;

//Works based on FIFO :First In First Out
public class TestQueueDemo1 {

	public static void main(String[] args) {
		
		Queue<Integer> q1=new LinkedList<>();
		
//		IllegalStateException :- if the element cannot be added at this time due to capacity restrictions.
		q1.add(6);
		q1.add(10);
		q1.add(9);
		q1.add(11);
		
		System.out.println(q1);//[6, 10, 9, 11]
		
//		Retrieves and removes the head of this queue
//		NoSuchElementException : If the queue is empty and we want to remove
		System.out.println(q1.remove());//6
		
//		Removes a single instance of the specified element from this collection
//		Returns false if there is no such object or element in queue
		System.out.println(q1.remove(9));//true
		System.out.println(q1);//[10, 11]
		

//		Retrieves, but does not remove, the head of this queue.
		System.out.println(q1.element());//10
		
		

	}

}
