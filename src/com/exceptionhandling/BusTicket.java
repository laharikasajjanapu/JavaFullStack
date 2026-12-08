package com.exceptionhandling;

import java.util.Scanner;

public class BusTicket {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		try {
			System.out.println("Book Your Ticket");
			System.out.println("Enter your age");
			int age=sc.nextInt();
			if(age<=0) {
				throw new InvalidAgeException();
			}
			
			System.out.println("Enter Amount to Pay");
			double amountToPay=5000;
			double amount=sc.nextDouble();
			if(amount<0 || amount<amountToPay || amount>amountToPay) {
				throw new InvalidAmountException();
			}
			
			System.out.println("Thank You");
		}
		catch(InvalidAmountException | InvalidAgeException e) {
			System.out.println(e);
		}

	}

}


class InvalidAmountException extends Exception{
	
}
class InvalidAgeException extends Exception{
	
}
