package com.multithreading;


class Thread1 extends  Thread{

	Thread2 t2;
	
	@Override
	public void run() {
		
		for(int i=1;i<=20;i++) {
			System.out.println(i);
			
		}
		
	}
	
}

class Thread2 extends  Thread{

	@Override
	public void run() {
		for(int i=21;i<=40;i++) {
			System.out.println(i);
		}
		
	}
	
}

class Thread3 extends  Thread{

	@Override
	public void run() {
		
		for(int i=41;i<=60;i++) {
			System.out.println(i);
		}
	}
	
}
public class JoiningThread {

	public static void main(String[] args) throws InterruptedException {

		Thread2 t2=new Thread2();
		Thread1 t1=new Thread1();
		Thread3 t3=new Thread3();
		
		t1.start();
		t1.join();
		
		t2.start();
		t2.join();
		
		t3.start();
		t3.join();
		
	}

}
