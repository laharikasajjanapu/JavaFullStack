package com.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	String username="Laharika";
	transient String password="123456";
	
	
}
public class TestSerializationDemo{
	
	
	public static void main(String[] args) throws IOException {
		System.out.println("Main Method Started");
		
		
		Employee e1=new Employee();
		File f=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Employee.ser");
		FileOutputStream fos=new FileOutputStream(f);
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(e1);
	}

}
