package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ConvertCollectionIntoArray {

	public static void main(String[] args) {
		
		Collection<String> fruits=new ArrayList<String>();
		fruits.add("Banana");
		fruits.add("Apple");
		fruits.add("PineApple");
		fruits.add("Papaya");
		fruits.add("Grapes");
		
		Object[] obj=fruits.toArray();
		
		System.out.println(obj.length);//5
		
		for(Object arr:obj) {
			System.out.println(arr);
		}
		
		
//		To get the size of the fruits collection we use size()
		System.out.println(fruits.size());//5
		
		
//		Convert Array into Collection
		String[] str= {"Apple","Banana","Papaya"};
		
		System.out.println(Arrays.toString(str));
		
//		Fixed-size List
		List<String> l1=Arrays.asList(str);
		
//		UnsupportedOperationException : We cannot add values to the collection because it is fixed size
//		l1.add("Grapes");
		System.out.println(l1);
		
//		So,we make it resizable by creating new list collection 
		List<String> l2=new ArrayList<>(Arrays.asList(str));
		l2.add("PineApple");
		System.out.println(l2);
		
		
//		Using Collections.addAll()
		
		String[] names= {"Java","Python","SQL"};
		List<String> list=new ArrayList<>();
		Collections.addAll(list, names);
		
		System.out.println(list);

	}

}
