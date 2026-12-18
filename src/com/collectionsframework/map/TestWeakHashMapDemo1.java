package com.collectionsframework.map;

import java.util.Map;
import java.util.WeakHashMap;

public class TestWeakHashMapDemo1 {

	public static void main(String[] args) throws InterruptedException {

		Map<Object, String> map = new WeakHashMap<>();

		Student s1 = new Student();
		map.put(s1, "Laharika");
		System.out.println(map);

		s1 = null;
		Thread.sleep(2000);
		System.gc();

		System.out.println(map);

	}

}

class Student {

	@Override
	public String toString() {
		return "student";
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize called");
	}
}
