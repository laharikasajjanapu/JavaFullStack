package com.fileio;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReadingContentFromConsoleOfFile {

	public static void main(String[] args) throws IOException {
		
		File f2=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Text.txt");
		f2.createNewFile();
		System.out.println("File created");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter file path : ");
		String path=sc.nextLine();
		
		
		File f=new File(path);
		Scanner in=new Scanner(f);
		
		while(in.hasNextLine()) {
			String data=in.nextLine();
			System.out.println(data);
		}

		sc.close();
		in.close();
	}

}

