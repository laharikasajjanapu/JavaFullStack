package com.multithreading;

public class MyThreadDemo3 extends Thread implements Runnable{
	
	public static void main(String[] args) {
		
		MyThreadDemo3 m=new MyThreadDemo3();
		Thread.currentThread().setPriority(1);
		
		
		m.setDaemon(true);
		
		m.start();
		
//		Calling start method for same thread can cause IllegalThreadStateException
//		m.start();

		
		for(int i=0;i<5;i++) {
			System.out.println("main : " + i);
		}
	}
	
	@Override
	public void run() {
		System.out.println("run method");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		for(int i=0;i<5;i++) {
			System.out.println("run : " + i);
		}
		
		Thread.yield();
	}

}
