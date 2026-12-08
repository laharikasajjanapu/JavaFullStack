package com.fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestDeserializationDemo {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		File f=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Employee.ser");
		
		FileInputStream fis=new FileInputStream(f);
		
		ObjectInputStream ois=new ObjectInputStream(fis);
		
		Employee e=(Employee) ois.readObject();
		
		System.out.println(e.username);
		System.out.println(e.password);

	}

}
