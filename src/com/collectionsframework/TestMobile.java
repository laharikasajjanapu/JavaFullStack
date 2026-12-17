package com.collectionsframework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		
		Mobile m1 = new Mobile("Samsung", "S24", 75000);
		Mobile m2 = new Mobile("Apple", "iPhone 16", 80000);
		Mobile m3 = new Mobile("OnePlus", "12R", 42000);
		Mobile m4 = new Mobile("Vivo", "V30", 35000);
		Mobile m5 = new Mobile("Redmi", "Note 14", 18000);
		
		List<Mobile> mobileList=Arrays.asList(m1,m2,m3,m4,m5);
		
		Collections.sort(mobileList);
		for(Mobile m:mobileList) {
			System.out.println(m);
		}
		
	}

}
