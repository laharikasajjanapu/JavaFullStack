package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo2 {

	public static void main(String[] args) {
		
		Set<String> days=new HashSet<>();
		days.add("Monday");
		days.add("Tuesday");
		days.add("Wednesday");
		days.add("Thursday");

		System.out.println("Monday: " + "Monday".hashCode());
		System.out.println("Tuesday: " + "Tuesday".hashCode());
		System.out.println("Wednesday: " + "Wednesday".hashCode());
		System.out.println("Thursday: " + "Thursday".hashCode());
		
		System.out.println(days);
	}

}
