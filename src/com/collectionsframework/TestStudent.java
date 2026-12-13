package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestStudent {

	public static void main(String[] args) {
		
		Student s1=new Student(1,"Laharika",21);
		Student s2=new Student(2,"Vennela",21);
		Student s3=new Student(3,"prasanna",21);
		Student s4=new Student(4,"Rasagna",21);
		
		List<Student> studentList=new ArrayList<>();
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		
//		System.out.println(studentList);
		
		for(Student s:studentList) {
			System.out.println(s);
		}

	}

}
