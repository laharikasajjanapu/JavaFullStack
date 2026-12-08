package com.oops;

class Person{
	String name;
	int id;
	
	
}

class Student1 extends Person{
	
	String department;
	
	void enrollStudent() throws Exception{
		System.out.println(name);
		System.out.println(id);
		System.out.println("Student enrolled");
	}
	
	Student1(String name,int id){
		this.id=id;
		this.name=name;
	}
}

class Teachers extends Person{
	String subject;
	
	void assignGrade() {
		System.out.println(name);
		System.out.println(id);
		System.out.println("Assigned Grades");
	}
	
	Teachers(String name,int id){
		this.id=id;
		this.name=name;
	}
	
}

class Staff extends Person{
	
	int salary;
	
	void preparesWork(){
		System.out.println(name);
		System.out.println(id);
		System.out.println("Prepares Work");
	}
	
	Staff(String name,int id){
		this.id=id;
		this.name=name;
	}
	
}
public class HeirarchicalInheritance{

	public static void main(String[] args) throws Exception{
		
		Student1 s1=new Student1("Lahari",106);
		Teachers t=new Teachers("Vennela",102);
		Staff s=new Staff("Abhgina",103);
		
		s1.enrollStudent();
		t.assignGrade();
		s.preparesWork();
	}

}
