package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileIODemo2 {

	public static void main(String[] args) throws IOException {
		
		File f=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Hello2.txt");
		boolean status=f.createNewFile();
		System.out.println(status);
		System.out.println(f.canExecute());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
//		System.out.println(f.delete());
		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());
		
		System.out.println(f.getFreeSpace());//same as getUsableSpace()
		System.out.println(f.getTotalSpace());
		System.out.println(f.getUsableSpace());
		System.out.println(f.getName());
		
		if(!f.exists()) {
			f.createNewFile();
			System.out.println("File Created");
		}
		else {
			System.out.println("The same file is already created");
		}
	}

}
