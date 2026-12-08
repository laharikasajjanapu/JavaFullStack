package com.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileIODemo3 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		File f=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\MyFolder");
		f.mkdir();
		
		File f2=new File(f,"hello1.txt");
		
		f2.createNewFile();
		
		if(f2.exists()) {
			System.out.println("File created succesfully");
		}
		
		FileReader fr=new FileReader(f2);
		
		try (BufferedReader br = new BufferedReader(fr)) {
			String line=br.readLine();
			
			while(line!=null) {
				System.out.println(line);
				Thread.sleep(1000);
				line=br.readLine();
			}

		}
		String[] names=f.list();
		int count=0;
		for(String name:names) {
			System.out.println(name);
			count++;
		}
		System.out.println(count);
	}

}
