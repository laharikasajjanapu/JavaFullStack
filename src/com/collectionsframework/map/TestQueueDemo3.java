package com.collectionsframework.map;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class TestQueueDemo3 {

	public static void main(String[] args) {
		
		Queue<Integer> q1=new PriorityQueue<>();
		
//		Priority works based on min heap
//		If we want reverse order or max heap then we use comparator with reverseOrder()
//		Queue<Integer> q1=new PriorityQueue<>(Comparator.reverseOrder());
		q1.offer(10);
		q1.offer(80);
		q1.offer(20);
		q1.offer(60);
		
		System.out.println(q1);
	}
}
