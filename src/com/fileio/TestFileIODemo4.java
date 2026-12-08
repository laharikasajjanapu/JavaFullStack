package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TestFileIODemo4 {

	public static void main(String[] args) throws IOException {
		System.out.println("Main method started");
		
		FileWriter fw=new FileWriter("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\Myfolder\\Laharika.txt");
		
//		try with resources is used to close all the connections and no need of finally block
		try (BufferedWriter br = new BufferedWriter(fw)) {
			br.write('A');
			br.newLine();
			br.write('B');
			br.newLine();
			br.write('C');
			br.newLine();
			br.write(40);
			br.flush();
		}
		
		try (PrintWriter pr = new PrintWriter("C:\\Users\\lahar\\OneDrive\\Pictures\\Screenshots\\Test\\MyFolder\\NewFile.txt")) {
			pr.println("Good Morning");
			pr.println("Sajjanapu Laharika");
			pr.flush();
		}
		fw.write(65);
		fw.write('\n');
		fw.write("Good Morning Everyone");
		fw.write('\n');
		fw.write("Java Programming");
		fw.write('\n');
		fw.flush();
	}

}
