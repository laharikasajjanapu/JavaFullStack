package com.collectionsframework;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class TestVectorDemo {

	public static void main(String[] args) {
		
//		We cannot access methods from vector because it is upcasting only list related mehods can be accessed
//		List<Integer> v1=new Vector<>();
		
		Vector<Integer> v=new Vector<>();
		
		v.addElement(0);
		v.addElement(1);
		v.addElement(2);
		v.addElement(3);
		v.addElement(4);
		v.addElement(5);
		
		Enumeration<Integer> en=v.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
//			v.addElement(6); --> OutOfMemoryError 
		}
		System.out.println(v);
	}

}
