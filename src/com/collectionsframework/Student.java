package com.collectionsframework;

public class Student {

	int sid;
	String sname;
	int age;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Student(int sid, String sname, int age) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.age = age;
	}
	
	public String toString() {
		return "Student info : [SID " +sid + " , S Name :"+sname + ", Age " + age + "]";
	}
	
}
