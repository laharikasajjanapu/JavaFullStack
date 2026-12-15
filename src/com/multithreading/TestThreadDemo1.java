package com.multithreading;

public class TestThreadDemo1 extends Thread{

	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread()); //Thread[#3,main,5,main]
		
		System.out.println("Main Method");
		
		TestThreadDemo1 t1=new TestThreadDemo1();
		
		
		t1.start();
		for(int i=0;i<=10;i++) {
			System.out.println("main " + i);
		}
		

	}
	
	public void run() {
		System.out.println(Thread.currentThread());//Thread[#26,Thread-0,5,main]
		for(int i=0;i<=10;i++) {
			System.out.println("run " + i);
		}
		
	}

}
