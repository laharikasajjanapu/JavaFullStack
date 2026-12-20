package com.multithreading;

public class MyThreadDemo4 extends Thread{

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("RED : STOP " );
		Thread.sleep(3000);

		System.out.println("ORANGE : READY TO GO " );
		Thread.sleep(3000);
		
		System.out.println("GREEN : GO " );
		Thread.sleep(3000);
	}

}
