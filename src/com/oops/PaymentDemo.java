package com.oops;

import java.util.Scanner;

class UPIPayment implements Payment{
	
	static Scanner sc=new Scanner(System.in);
	
	long id;
	
	public UPIPayment(long id) {
		this.id=id;
	}

	@Override
	public void makePayment() {
		System.out.println("Enter Your ID for UPI Payment");
		long l1=sc.nextLong();
		
		if(l1==id) {
			displayMessage();
		}
	}

	@Override
	public void displayMessage() {
		System.out.println("UPI Payment Successful");
	}
	
}

class CreditCardPayment implements Payment{
	
	static Scanner sc=new Scanner(System.in);
	
	long id;
	
	CreditCardPayment(long id){
		this.id=id;
	}

	@Override
	public void makePayment() {
		System.out.println("Enter Your ID of Credit Card");
		long l1=sc.nextLong();
		
		if(l1==id) {
			displayMessage();
		}
	}

	@Override
	public void displayMessage() {
		System.out.println("Money has been Credited");
	}
	
	
}

class NetBanking implements Payment{
	
	static Scanner sc=new Scanner(System.in);
	int id;
	
	NetBanking(int id){
		this.id=id;
	}
	@Override
	public void makePayment() {
		System.out.println("Enter Your ID of Net Banking");
		long l1=sc.nextLong();
		
		if(l1==id) {
			displayMessage();
		}
		
	}
	
	@Override
	public void displayMessage() {
		System.out.println("Payment Successful");
	}
	
	
}

public class PaymentDemo {
	
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		
		Payment p1=new UPIPayment(1234243232);
		Payment p2=new CreditCardPayment(1234556778);
		Payment p3=new NetBanking(1245678909);
		
		p1.makePayment();
		p2.makePayment();
		p3.makePayment();
	}

}
