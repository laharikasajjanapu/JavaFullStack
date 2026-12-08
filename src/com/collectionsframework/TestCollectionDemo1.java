package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		
		Collection<Integer> o=new ArrayList<>();
		
//		The method add(Integer) in the type Collection<Integer> is not applicable for the arguments (String)
//		o.add("null");
		
//		Warning : insert "Dimensions" to complete ReferenceType <E>
		
		Collection<Object> o1=new ArrayList<>();
		o1.add("name");
		System.out.println(o1);
		
		Collection<Integer> c=new ArrayList<>();

		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(50);
		c.add(60);
		
		Collection<String> c1=new ArrayList<>();
		
		c1.add("name");
		c1.add("value");
		
//		Type safety: The method add(Object) belongs to the raw type Collection. 
//		References to generic type Collection<E> should be parameterized
		Collection<String> friends=new ArrayList<>();
		
		friends.add("Laharika");
		friends.add("Vennela");
		friends.add("Rasagna");
		friends.add("Prasanna");
		
		
		System.out.println(c);
		System.out.println(friends);
		
		Collection<String> c2=new ArrayList<>();
		
//		Adds all of the elements in the specified collection to this collection (optional operation).
		c2.addAll(friends);
		c2.addAll(c1);
		
//		Removes all of the elements from this collection (optional operation).
		c1.clear();
		
		System.out.println(c1);
		
		System.out.println(c2);
		
//		Returns true if this collection contains the specified element
		System.out.println(friends.contains("Laharika"));
		
		Collection<String> c3=new ArrayList<>();
		
//		Returns true if this collection contains all of the elements in the specified collection.
		System.out.println(c2.containsAll(c3));
	}

}
