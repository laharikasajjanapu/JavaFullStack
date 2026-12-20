package com.multithreading;

public class MyThreadDemo1 extends Thread {

	public static void main(String[] args) {

		System.out.println("Main method started");
		MyThreadDemo1 m = new MyThreadDemo1();

//		start cause the thread to begin execution
//		the java virtual machine calls the run method of this thread

		m.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("main " + i);
		}

	}

	public void run() {
		System.out.println(Thread.currentThread());// Thread[#26,Thread-0,5,main]
		for (int i = 0; i <= 10; i++) {
			System.out.println("run " + i);
		}

	}

}
