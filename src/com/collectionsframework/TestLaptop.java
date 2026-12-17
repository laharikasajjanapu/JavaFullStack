package com.collectionsframework;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		
		Laptop l1 = new Laptop("HP", "Pavilion 15", 55000, 16);
		Laptop l2 = new Laptop("Dell", "Inspiron 15", 60000, 8);
		Laptop l3 = new Laptop("Lenovo", "IdeaPad Slim 5", 65000, 16);
		Laptop l4 = new Laptop("Asus", "VivoBook 15", 48000, 8);
		
		List<Laptop> laptopList=Arrays.asList(l1,l2,l3,l4);
		
//		Anonymous class implements inner class
		Comparator<Laptop> c=new Comparator<Laptop>() {
			@Override
			public int compare(Laptop o1, Laptop o2) {
				if(o1.price<o2.price) {
					return -1;
				}
				else if(o1.price>o2.price){
					return 1;
				}
				else {
					return 0;
				}
				
			}
		};
		
		Collections.sort(laptopList,c);
		
		for(Laptop l:laptopList) {
			System.out.println(l);
		}
	}

}
