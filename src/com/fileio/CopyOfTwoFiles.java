package com.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyOfTwoFiles {

	public static void main(String[] args) throws IOException,InterruptedException {
		System.out.println("Main Method Started");
		File f1=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\MyFolder\\copy1.txt");
		File f2=new File("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\MyFolder\\copy2.txt");
		
		f1.createNewFile();
		f2.createNewFile();
		
		FileWriter fw=new FileWriter("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\MyFolder\\cop3.txt");
		
		FileReader fr1=new FileReader(f1);
		
		BufferedReader br1=new BufferedReader(fr1);
		
		String st1=br1.readLine();
		
		while(st1!=null) {
			System.out.println(st1);
			fw.write(st1);
			fw.write("\n");
			Thread.sleep(1000);
			st1=br1.readLine();
		}
		
		
		FileReader fr2=new FileReader(f2);
		
		BufferedReader br2=new BufferedReader(fr2);
		
		
		String st2=br2.readLine();
		
		while(st2!=null) {
			System.out.println(st2);
			fw.write(st2);
			fw.write("\n");
			Thread.sleep(1000);
			st2=br2.readLine();
		}
		
		br1.close();
        br2.close();
        fw.close();

	}

}
