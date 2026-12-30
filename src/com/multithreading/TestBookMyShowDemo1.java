package com.multithreading;

class  BookMyShow{
	
	int total_tickets=20;
	
	synchronized void bookYourMovieTickets(int tickets,String name) {
		if(tickets<=total_tickets) {
			System.out.println("Congratulations !!  Your " + tickets + " Tickets have been booked successfully mr/mrs  " + name);
			total_tickets=total_tickets-tickets;
			System.out.println("Available Total Tickets  : " + total_tickets);
		}
		else {
			
			System.err.println("Sold Out/HouseFull");
			System.err.println("Available Total Tickets  : " + total_tickets);
		}
	}
}

class Customer extends Thread{
	
	String customerName;
	int tickets;
	BookMyShow bms;
	
	public Customer(String customerName,int tickets,BookMyShow bms) {
		this.customerName=customerName;
		this.tickets=tickets;
		this.bms=bms;
	}
	
	@Override
	public void run() {
		bms.bookYourMovieTickets(tickets, customerName);
	}
}
public class TestBookMyShowDemo1 {

	static BookMyShow bms=new BookMyShow();
	public static void main(String[] args) {
		System.out.println("Welcome to BookMyShow !!!");
		
		Customer c1=new Customer("Laharika",6,bms);
		c1.start();

		Customer c2=new Customer("Vennela",6,bms);
		c2.start();
		
		Customer c3=new Customer("Rasagna",6,bms);
		c3.start();
		
		Customer c4=new Customer("Niharika",6,bms);
		c4.start();
	}

}
