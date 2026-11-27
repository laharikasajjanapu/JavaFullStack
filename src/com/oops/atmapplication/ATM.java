package com.oops.atmapplication;

public class ATM {
	
	private long accountNumber;
	private String CustomerName;
	private double balance;
	private long pin;
	
	public ATM(long accountNumber,String CustomerName,double balance,long pin) {
		this.accountNumber=accountNumber;
		this.CustomerName=CustomerName;
		this.balance=balance;
		this.pin=pin;
	}
	
	public void setAccountNumber(long accountNumber) {
		this.accountNumber=accountNumber;
	}
	
	public long getAccountNumber() {
		return accountNumber;
	}
	
	public void setAccountHolderName(String CustomerName) {
		this.CustomerName=CustomerName;
	}
	
	public String getAccountHolderName() {
		return CustomerName;
	}
	
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public double getBalance() {
		return balance;
	}
	public void setPin(long pin) {
		this.pin=pin;
	}
	public long getPin() {
		return pin;
	}
	
	
}
