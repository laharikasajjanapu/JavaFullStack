package com.java8features;

import java.sql.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Student{
	
	String name;
	double marks;
	
	public Student(String name,double marks) {
		super();
		this.name=name;
		this.marks=marks;
	}
}
public class PredefinedFunctionalInterfaces1 {

	public static void main(String[] args) {
		Student s1=new Student("Laharika",80);
		Student s2=new Student("Ramya",90);
		Student s3=new Student("Vennela",76);
		Student s4=new Student("Roshini",98);
		
		
		Function<Student,String> f1 = (st) -> {
			String grade;
			
			if(st.marks>=90) {
				grade="A";
			}
			else if(st.marks>=80) {
				grade="B";
			}
			else if(st.marks>=70) {
				grade="C";
			}
			else if(st.marks>=60) {
				grade="D";
			}
			else if(st.marks>=35){
				grade="P";
			}
			else {
				grade="F";
			}
			
			return grade;
			
		};
		
		Supplier<java.util.Date> sp= () ->{
			java.util.Date d=new java.util.Date();
			return d;
		};
		
		Predicate<Student> p1 = (st) -> st.marks>=80;
		Predicate<Student> p2 = (st) -> st.name.contains("r");
		Predicate<Student> p3 = p1.and(p2);
		
		Consumer<Student> c = (s) -> {
			System.out.println(s.name);
			System.out.println(s.marks);
			System.out.println("Grade : "+f1.apply(s));
			System.out.println(sp.get());
			System.out.println("-----------------------");
		};
		
		Student[] students= {s1,s2,s3,s4};
		
		for(Student s:students) {
			if(p3.test(s)) {
				c.accept(s);
			}
		}

	}

}
