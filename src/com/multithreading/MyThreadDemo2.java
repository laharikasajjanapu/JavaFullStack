package com.multithreading;

//Implements Runnable is recommended approach : WE can extend any other class and also get functionalities from thread
//Because thread implements runnable
public class MyThreadDemo2 implements Runnable{

	public static void main(String[] args) {
		
		MyThreadDemo2 m=new MyThreadDemo2();
		
		Thread t=new Thread(m);
		t.start();
		
		for(int i=0;i<=5;i++) {
			System.out.println("main" + i);
		}
		
		m.run();
		
//		we can overload the run method in a thread class with different parameters
		m.run(0);
		
	}
	
//	 we can override the start method but it prevents thread creation because start() method behaves like a normal method

	@Override
	public void run() {
		System.out.println("Run method");
		for(int i=0;i<=5;i++) {
			System.out.println("run" + i);
		}
		
	}
	
	public void run(int i) {
		System.out.println(i);
	}

}
