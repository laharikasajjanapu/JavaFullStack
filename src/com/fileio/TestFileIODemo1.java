package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileIODemo1 {

	public static void main(String[] args) throws IOException,InterruptedException, ClassNotFoundException{
		
		System.out.println("Method started");
		
		File f=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Laharika.txt");
		f.createNewFile();
		
		try (FileReader fr = new FileReader(f)) {
			
			int i=fr.read();
			
			while(i!=-1) {
				System.out.print((char)i);
				Thread.sleep(100);
				i=fr.read();
			}
		}

	}

}
