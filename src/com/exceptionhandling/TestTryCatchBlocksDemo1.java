package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestTryCatchBlocksDemo1 {

	public static void main(String[] args) {

		try {

			int totalMarks = 100;
			int count = 0;

			int average = totalMarks / count;
			System.out.println(average);
		} catch (ArithmeticException ae) {
			System.out.println(ae);
		} catch (Exception e) {
			System.out.println(e);
		}

		try {
			String[] students = { "Lahari", "Vennela", "Rasagna" };
			System.out.println(students[5]);
		} catch (ArrayIndexOutOfBoundsException i) {
			System.out.println(i.getMessage());
			i.printStackTrace();
		}

		try {
			String username = "Java";
			System.out.println(username.charAt(5));
		} catch (StringIndexOutOfBoundsException s) {
			System.out.println(s.getMessage());
		}
		try {
			String studentName = null;
			System.out.println(studentName.length());
		} catch (NullPointerException e) {
			System.out.println(e.toString());
		}

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Student marks");
			int n = sc.nextInt();
			System.out.println(n);
			sc.close();
		} catch (InputMismatchException e) {
			System.out.println(e.toString());
		}

	}

}
